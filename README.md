# Arivoli User Service

User profile and business data service for Arivoli Academy.

## Purpose

This service owns **user profile and business data**:

- User profiles linked to auth identities
- Contact information
- Addresses
- User preferences

It does **not** own authentication, credentials, login, signup, token generation, roles, or permissions. Those belong to **arivoli-auth-service**.

## Relation with arivoli-auth-service

| arivoli-auth-service | arivoli-user-service |
|----------------------|----------------------|
| Signup / signin | Profile creation after auth |
| JWT issuing | JWT validation only |
| Roles & permissions | Permission checks via JWT claims |
| `auth_users.id` | `user_profiles.auth_user_id` reference |

Each profile is linked to an auth user via `authUserId` (JWT `sub` claim).

## Tech Stack

- Java 21
- Spring Boot 3.4
- MySQL + Flyway
- Spring Data JPA
- Lombok + MapStruct
- Maan frameworks (core, web, data, security)

## API Endpoints

Base URL (local): **http://localhost:8083/api/user**

| Method | Path | Permission | Access |
|--------|------|------------|--------|
| GET | `/v1/users/me` | USER_PROFILE_VIEW | Protected |
| POST | `/v1/users/me/profile` | USER_PROFILE_CREATE | Protected |
| PUT | `/v1/users/me/profile` | USER_PROFILE_UPDATE | Protected |
| GET | `/v1/users/me/contact` | USER_PROFILE_VIEW | Protected |
| PUT | `/v1/users/me/contact` | USER_PROFILE_UPDATE | Protected |
| GET | `/v1/users/me/addresses` | USER_PROFILE_VIEW | Protected |
| POST | `/v1/users/me/addresses` | USER_PROFILE_UPDATE | Protected |
| PUT | `/v1/users/me/addresses/{addressId}` | USER_PROFILE_UPDATE | Protected |
| DELETE | `/v1/users/me/addresses/{addressId}` | USER_PROFILE_UPDATE | Protected |
| PUT | `/v1/users/me/addresses/{addressId}/primary` | USER_PROFILE_UPDATE | Protected |
| GET | `/v1/users/me/preferences` | USER_PROFILE_VIEW | Protected |
| PUT | `/v1/users/me/preferences` | USER_PROFILE_UPDATE | Protected |
| GET | `/v1/users/{authUserId}` | USER_PROFILE_ADMIN_VIEW | Admin |
| PUT | `/v1/users/{authUserId}/activate` | USER_PROFILE_ADMIN_UPDATE | Admin |
| PUT | `/v1/users/{authUserId}/deactivate` | USER_PROFILE_ADMIN_UPDATE | Admin |

Full URLs: `/api/user/v1/users/...`

## Database Tables

| Table | Purpose |
|-------|---------|
| `user_profiles` | Core profile linked to auth user |
| `user_contacts` | One contact record per profile |
| `user_addresses` | Multiple addresses per profile |
| `user_preferences` | One preference record per profile |

Default database name: `arivoli_user_db`

## JWT Dependency

This service validates JWTs issued by **arivoli-auth-service**. Configure the same secret and issuer:

```yaml
maan:
  security:
    jwt:
      issuer: arivoli-academy
      secret: ${JWT_SECRET}
```

Required permissions must be present in the JWT `permissions` claim.

## Local Setup

### Prerequisites

- Java 21
- MySQL 8+
- Valid JWT from arivoli-auth-service (or use matching test secret locally)

### Setup

```bash
cp env/env.local.example env/env.local.dev
# Edit env/env.local.dev with DB credentials and JWT secret (must match auth-service)
./gradlew bootRun
```

Service URL: **http://localhost:8083/api/user**

Swagger (local): **http://localhost:8083/api/user/swagger-ui.html**

## Sample curl Commands

Replace `<token>` with a JWT from arivoli-auth-service.

```bash
# Create profile
curl -X POST http://localhost:8083/api/user/v1/users/me/profile \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{"displayName":"Demo User","firstName":"Demo","lastName":"User"}'

# Get my profile
curl http://localhost:8083/api/user/v1/users/me \
  -H "Authorization: Bearer <token>"

# Update contact
curl -X PUT http://localhost:8083/api/user/v1/users/me/contact \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{"email":"demo@example.com","mobileNumber":"9876543210","preferredContactMethod":"EMAIL"}'
```

## Migration / Cutover Note

This is a **new** service replacing the legacy `academy-user-service` after:

1. Deployment of arivoli-user-service
2. Frontend integration against `/api/user/v1/users/*`
3. Verified data migration from the old service

Do not remove the existing user service until cutover is complete.

## Docker

Build from this service repository root (Maan libs resolve from Maven Central):

```bash
docker build -t arivoli-user-service .
cp env/env.docker.example env/env.docker.dev
docker run --rm --env-file env/env.docker.dev -p 8083:8083 --add-host=host.docker.internal:host-gateway arivoli-user-service
```

Full stack: see `arivoli-orchestration-service/docker-compose.yml`.

## Cloud Run (GCP)

See **[deploy/GCP.md](deploy/GCP.md)**. Port **8083**, secrets `academy-db-password` + `arivoli-jwt-secret` (same DB credentials as academy-user-service).

## Build & Test

```bash
./gradlew clean build
```

## License

Apache License 2.0
