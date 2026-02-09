# 🚀 Enterprise Multi-Tenant Compliance & Workflow Platform

A production-grade SaaS backend system demonstrating enterprise architecture patterns, multi-tenancy, security depth, and AI integration.

> **IMPORTANT:** This project is designed to stand out in interviews. Every feature is chosen to demonstrate real-world enterprise skills.

## Tech Stack (Latest Versions - February 2026)

| Layer | Technology | Version |
|-------|------------|---------|
| Language | Java | **25 LTS** |
| Framework | Spring Boot | **4.0.x** |
| Security | Spring Security | **7.x** + JWT |
| Database | PostgreSQL | **18** |
| ORM | Spring Data JPA | + Hibernate **7.x** |
| Migration | Flyway | **11.x** |
| Cache | Redis | **8.x** |
| AI Integration | OpenAI / Gemini API | Latest |
| Vector DB | pgvector | **0.9.x** |
| File Storage | MinIO (S3-compatible) | SDK **8.6.0** |
| Mapping | MapStruct | **1.6.3** |
| Testing | JUnit 5 + Mockito + Testcontainers | **2.0.x** |
| API Docs | OpenAPI 3 (Springdoc) | **2.x** |
| DevOps | Docker + docker-compose + GitHub Actions | Latest |

## Architecture

```
com.compliance.platform
├── config/                 # Configuration classes
├── security/               # JWT, filters, RBAC
├── common/                 # Shared utilities, exceptions, responses
├── tenant/                 # Multi-tenancy module
├── user/                   # User management
├── workflow/               # Approval workflows
├── document/               # Document management + AI
├── audit/                  # Audit logging (AOP)
├── analytics/              # Metrics & reporting
└── ai/                     # AI services (RAG, classification)
```

### Module Layering

```
controller/     → REST endpoints
service/        → Business logic
domain/         → Entities
repository/     → Data access
dto/            → Request/Response DTOs
mapper/         → Entity ↔ DTO mapping
```

## Quick Start

### Prerequisites

- Java 21
- Docker & Docker Compose
- Maven 3.9+

### Start Infrastructure

```bash
cd docker
docker-compose up -d
```

### Run Application

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Access Swagger UI

Open http://localhost:8080/swagger-ui.html

## API Endpoints

### Authentication
```
POST   /api/v1/auth/register
POST   /api/v1/auth/login
POST   /api/v1/auth/refresh
POST   /api/v1/auth/password-reset
```

### Users
```
GET    /api/v1/users
GET    /api/v1/users/{id}
PUT    /api/v1/users/{id}
DELETE /api/v1/users/{id}
PUT    /api/v1/users/{id}/roles
```

### Documents
```
POST   /api/v1/documents/upload
GET    /api/v1/documents
GET    /api/v1/documents/{id}
GET    /api/v1/documents/{id}/download
PUT    /api/v1/documents/{id}
DELETE /api/v1/documents/{id}
GET    /api/v1/documents/{id}/versions
```

### Workflows
```
POST   /api/v1/workflows/templates
GET    /api/v1/workflows/templates
POST   /api/v1/workflows/start
GET    /api/v1/workflows/my-pending
POST   /api/v1/workflows/{id}/approve
POST   /api/v1/workflows/{id}/reject
GET    /api/v1/workflows/{id}/history
```

### Analytics
```
GET    /api/v1/analytics/workflows/completion-rate
GET    /api/v1/analytics/workflows/avg-approval-time
GET    /api/v1/analytics/documents/by-category
GET    /api/v1/analytics/users/activity
```

### AI
```
POST   /api/v1/ai/classify-document
POST   /api/v1/ai/chat
GET    /api/v1/ai/similar-documents/{id}
```

## Project Structure

```
project-java/
├── src/
│   ├── main/
│   │   ├── java/com/compliance/platform/
│   │   │   ├── CompliancePlatformApplication.java
│   │   │   ├── config/
│   │   │   ├── security/
│   │   │   ├── common/
│   │   │   ├── tenant/
│   │   │   ├── user/
│   │   │   ├── document/
│   │   │   ├── workflow/
│   │   │   ├── audit/
│   │   │   ├── analytics/
│   │   │   └── ai/
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-dev.yml
│   │       ├── application-prod.yml
│   │       └── db/migration/
│   └── test/
├── docker/
│   ├── Dockerfile
│   └── docker-compose.yml
├── .github/workflows/ci.yml
├── pom.xml
└── README.md
```

## Development Phases

| Phase | Week | Focus |
|-------|------|-------|
| 1 | 1-2 | Foundation: Project setup, multi-tenancy, security |
| 2 | 3-4 | Core Modules: User, Document, Workflow |
| 3 | 5-6 | Enterprise: Audit, Analytics, Caching |
| 4 | 7-8 | AI Integration: Classification, RAG, Embeddings |
| 5 | 9-10 | Production: Testing, Docker, CI/CD |

## Testing

```bash
# Unit tests
mvn test

# Integration tests (requires Docker)
mvn verify -P integration-test

# Coverage report
mvn jacoco:report
```

## What This Proves in Interviews

- ✅ Multi-tenant architecture design
- ✅ Production-grade security implementation
- ✅ Domain-driven module structure
- ✅ AI/ML integration in enterprise context
- ✅ Testing discipline (unit + integration)
- ✅ DevOps awareness (Docker, CI/CD)
- ✅ Database design and optimization
- ✅ Caching strategies
- ✅ API documentation standards

## License

MIT
