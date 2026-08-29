# Arivoli User Service

User profile and business data service for Arivoli Academy.

| | |
|---|---|
| **Port** | `8083` |
| **Context path** | `/api/user` |
| **Health** | `GET /api/user/actuator/health` |
| **Swagger (local/h2)** | `http://localhost:8083/api/user/swagger-ui.html` |

## Purpose

This service owns **user profile and business data**:

- User profiles linked to auth identities
- Contact information, addresses, preferences

It does **not** own authentication, credentials, roles, or permissions — those belong to **arivoli-auth-service**.

| arivoli-auth-service | arivoli-user-service |
|----------------------|----------------------|
| Signup / signin | Profile creation after auth |
| JWT issuing | JWT validation only |
| Roles & permissions | Permission checks via JWT claims |
| `auth_users.id` | `user_profiles.auth_user_id` |

## Tech stack

- Java 21, Spring Boot 3.4
- PostgreSQL + Flyway (H2 in-memory for zero-setup dev)
- Spring Data JPA, Lombok, MapStruct, Maan frameworks

## API endpoints

Base URL (local): **http://localhost:8083/api/user**

| Method | Path | Permission |
|--------|------|------------|
| GET | `/v1/users/me` | USER_PROFILE_VIEW |
| POST | `/v1/users/me/profile` | USER_PROFILE_CREATE |
| PUT | `/v1/users/me/profile` | USER_PROFILE_UPDATE |
| GET/PUT | `/v1/users/me/contact` | VIEW / UPDATE |
| GET/POST/PUT/DELETE | `/v1/users/me/addresses` | VIEW / UPDATE |
| GET/PUT | `/v1/users/me/preferences` | VIEW / UPDATE |
| GET | `/v1/users/{authUserId}` | USER_PROFILE_ADMIN_VIEW |
| PUT | `/v1/users/{authUserId}/activate\|deactivate` | USER_PROFILE_ADMIN_UPDATE |

Default database: `arivoli_user_db`

---

## Local development

### Prerequisites

- Java 21
- **arivoli-auth-service** running (for JWT tokens) when testing protected APIs
- Optional: Docker (shared PostgreSQL)

### Profiles

| Profile | Database | When to use |
|---------|----------|-------------|
| **`h2`** (default) | In-memory H2 | Quick tests |
| **`local`** | PostgreSQL | Full local stack |
| **`docker`** | PostgreSQL in Compose | Container runs |
| **`gcp`** | Cloud SQL PostgreSQL | Cloud Run |

### Option A — H2 (fastest)

```bash
./gradlew bootRun
```

Verify:

```bash
curl http://localhost:8083/api/user/actuator/health
```

### Option B — PostgreSQL (recommended)

**1. Start shared Postgres:**

```bash
cd ../arivoli-orchestration-service
docker compose -f docker-compose.postgres.yml up -d
```

**2. Configure env:**

```bash
cp env/env.local.example env/env.local.dev
```

```properties
SPRING_PROFILES_ACTIVE=local
DB_HOST=localhost
DB_PORT=5432
DB_NAME=arivoli_user_db
DB_USERNAME=postgres
DB_PASSWORD=postgres
JWT_SECRET=<must-match-auth-service-AUTH_JWT_SECRET>
```

**3. Run:**

```bash
./gradlew bootRun
```

### Full local stack startup order

| Step | Service | Port |
|------|---------|------|
| 1 | PostgreSQL | 5432 — `docker compose -f docker-compose.postgres.yml up -d` |
| 2 | Auth | 8082 |
| 3 | **User** (this) | 8083 |
| 4 | Ecommerce | 8084 |
| 5 | Orchestration | 8500 |

---

## Environment configuration

| Variable | Description | Default |
|----------|-------------|---------|
| `SPRING_PROFILES_ACTIVE` | Active profile | `h2` |
| `PORT` | Server port | `8083` |
| `DB_HOST` / `DB_PORT` / `DB_NAME` | PostgreSQL connection | `localhost:5432` / `arivoli_user_db` |
| `DB_USERNAME` / `DB_PASSWORD` | DB credentials | per environment |
| `JWT_SECRET` | Must match auth `AUTH_JWT_SECRET` | required |
| `APP_CORS_ALLOWED_ORIGINS` | CORS origins | profile-specific |

Templates: `env/env.h2.dev`, `env/env.local.example`, `env/env.docker.example`, `env/env.gcp.example`

---

## Sample curl

Replace `<token>` with a JWT from auth-service (via orchestration signin or auth `/v1/signin`).

```bash
curl -X POST http://localhost:8083/api/user/v1/users/me/profile \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{"displayName":"Demo User","firstName":"Demo","lastName":"User"}'
```

---

## Docker

```bash
docker build -t arivoli-user-service .
cp env/env.docker.example env/env.docker.dev
docker run --rm --env-file env/env.docker.dev -p 8083:8083 \
  --add-host=host.docker.internal:host-gateway arivoli-user-service
```

Full stack: `arivoli-orchestration-service/docker-compose.yml`

---

## Build & test

```bash
./gradlew clean build
```

---

## Deployment

### GCP Cloud Run (summary)

Full runbook: **[deploy/GCP.md](deploy/GCP.md)**

| Item | Value |
|------|-------|
| Port | `8083` |
| Profile | `gcp` |
| Database | Cloud SQL PostgreSQL — `arivoli_user_db` |
| Image | `…/arivoli-services/arivoli-user-service` |
| Secrets | `DB_PASSWORD=academy-db-password:latest`, `JWT_SECRET=arivoli-jwt-secret:latest` |

**Quick deploy:**

```bash
docker build -t asia-south1-docker.pkg.dev/arivoli-academy/arivoli-services/arivoli-user-service:latest .
docker push asia-south1-docker.pkg.dev/arivoli-academy/arivoli-services/arivoli-user-service:latest

gcloud run deploy arivoli-user-service \
  --project=arivoli-academy \
  --region=asia-south1 \
  --image=asia-south1-docker.pkg.dev/arivoli-academy/arivoli-services/arivoli-user-service:latest \
  --add-cloudsql-instances=arivoli-academy:asia-south1:arivoli-postgres-prod \
  --env-vars-file=env/env.gcp.prod.yaml \
  --set-secrets=DB_PASSWORD=academy-db-password:latest,JWT_SECRET=arivoli-jwt-secret:latest \
  --allow-unauthenticated \
  --port=8083
```

Deploy **after auth**, **before orchestration**. Paste the Cloud Run URL into orchestration `USER_SERVICE_URL`.

---

## License

Apache License 2.0
