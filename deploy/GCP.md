# GCP Cloud Run Deployment — arivoli-user-service

Deploy using:

- `SPRING_PROFILES_ACTIVE=gcp`
- `APP_ENV=dev|qa|uat|prod`
- env file from `env/env.gcp.<stage>.yaml`
- container port **8083** (same as local; do not change)

Context path: `/api/user`  
Health: `GET /api/user/actuator/health`

## Prerequisites

- GCP project: `arivoli-academy`
- Region: `asia-south1`
- Cloud SQL: `arivoli-academy:asia-south1:arivoli-academy-db` (same instance as academy-user-service)
- MySQL user `academy_user` (same user / password secret as academy-user-service)
- Artifact Registry: `arivoli-services`
- Database `arivoli_user_db` created on that instance

## 1. Create database (reuse existing user)

```sql
CREATE DATABASE IF NOT EXISTS arivoli_user_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

-- Reuse academy_user from academy-user-service (same password)
GRANT ALL PRIVILEGES ON arivoli_user_db.* TO 'academy_user'@'%';
FLUSH PRIVILEGES;
```

Secrets (reuse existing; JWT shared with auth):

```bash
# Already used by academy-user-service:
# --set-secrets=DB_PASSWORD=academy-db-password:latest
# JWT: arivoli-jwt-secret (same as auth-service)
```

## 2. Build and push image

From this repository root:

```bash
gcloud auth configure-docker asia-south1-docker.pkg.dev

docker build -t asia-south1-docker.pkg.dev/arivoli-academy/arivoli-services/arivoli-user-service:latest .
docker push asia-south1-docker.pkg.dev/arivoli-academy/arivoli-services/arivoli-user-service:latest
```

## 3. Deploy to Cloud Run

| Stage | Env file |
|-------|----------|
| dev | `env/env.gcp.dev.yaml` |
| qa | `env/env.gcp.qa.yaml` |
| uat | `env/env.gcp.uat.yaml` |
| prod | `env/env.gcp.prod.yaml` |

```bash
gcloud run deploy arivoli-user-service \
  --project=arivoli-academy \
  --region=asia-south1 \
  --platform=managed \
  --image=asia-south1-docker.pkg.dev/arivoli-academy/arivoli-services/arivoli-user-service:latest \
  --add-cloudsql-instances=arivoli-academy:asia-south1:arivoli-academy-db \
  --env-vars-file=env/env.gcp.prod.yaml \
  --set-secrets=DB_PASSWORD=academy-db-password:latest,JWT_SECRET=arivoli-jwt-secret:latest \
  --allow-unauthenticated \
  --port=8083 \
  --memory=512Mi \
  --cpu=1 \
  --min-instances=0 \
  --max-instances=3
```

Do **not** set `PORT` in the env file. Cloud Run injects it from `--port=8083`.

After deploy, capture the service URL (needed by orchestration):

```bash
gcloud run services describe arivoli-user-service \
  --project=arivoli-academy \
  --region=asia-south1 \
  --format='value(status.url)'
```

Example: `https://arivoli-user-service-xxxxx-as.a.run.app`

## 4. Verify

```bash
curl "$(gcloud run services describe arivoli-user-service --project=arivoli-academy --region=asia-south1 --format='value(status.url)')/api/user/actuator/health"
```

## IAM

Same Cloud SQL + Secret Manager roles as auth-service (default Compute Engine SA).

## Notes

- Prefer exposing only **orchestration** to browsers. User can later use `--ingress=internal`.
- Feign base URL is the Cloud Run origin only — no `/api/user` suffix.
- This is separate from legacy `academy-user-service` (`/user` on port 8081).
