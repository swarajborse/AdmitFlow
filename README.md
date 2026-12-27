# AdmitFlow

Monorepo scaffold: Spring Boot 3 API + React/TypeScript frontend + PostgreSQL + Redis.

## Prerequisites (day one)

- JDK 21 — `java -version`
- Docker Desktop — `docker --version` (must be running)
- Node.js 22 (24 also works) — `node --version`
- Git, and IntelliJ IDEA or VS Code

```bash
java -version && docker --version
```

## Repository

```bash
git clone https://github.com/swarajborse/AdmitFlow
cd AdmitFlow
```

## 1. Database + Redis (Docker Compose)

```bash
cp .env.example .env   # local-dev defaults only; .env is git-ignored
docker compose up -d postgres redis
docker compose ps      # wait until both show "healthy"
```

PostgreSQL: `localhost:5433` (host port 5433 avoids clashing with a local PostgreSQL
on 5432; set `POSTGRES_PORT=5432` in `.env` if that port is free), db/user/password
`admitflow` (dev defaults — override in `.env`).
Redis: `localhost:6379`.

## 2. Backend (Spring Boot 3.5.16, Java 21)

`backend/` — Web, Security, Data JPA, Validation, Actuator, PostgreSQL driver,
Flyway, and Testcontainers (test scope).

Secrets are read from environment variables in
`backend/src/main/resources/application.properties`
(`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`) — never commit them.

```bash
# PowerShell: load the dev values from .env.example into your session first, e.g.
#   $env:DB_URL="jdbc:postgresql://localhost:5433/admitflow"; $env:DB_USERNAME="admitflow"; $env:DB_PASSWORD="admitflow"
cd backend
./mvnw test            # Windows: .\mvnw.cmd test  — Testcontainers starts PostgreSQL
./mvnw spring-boot:run # API on http://localhost:8080  (health: /actuator/health)
```

> Note: Spring Initializr (Dec 2026) only generates Boot ≥ 4.0, so `backend/pom.xml`
> pins Boot **3.5.16** (latest 3.5.x we verified) explicitly with the Boot 3 starter
> names (`spring-boot-starter-web`, `flyway-core`, …), and pins
> `testcontainers.version` to **1.21.4** — the 1.20.x line bundled with older
> Boot 3 releases cannot talk to Docker Engine 29 / current Docker Desktop.

## 3. Frontend (React + Vite + TypeScript)

`frontend/` was scaffolded with `npm create vite@latest frontend -- --template react-ts`.

```bash
cd frontend
npm install
npm run dev     # http://localhost:5173
npm run build   # type-check + production build
```

## 4. CI (GitHub Actions)

Every push / pull request runs `.github/workflows/ci.yml`:

- **backend:** `./mvnw -B test` on JDK 21 — Testcontainers starts a real
  PostgreSQL (the GitHub runner provides Docker) for the tenant and numbering tests.
- **frontend:** `npm ci && npm run build` on Node 22.

## Layout

```
docker-compose.yml          PostgreSQL 16 + Redis 7 (healthchecks, named volumes)
.env.example                copy to .env (git-ignored) — dev defaults only
backend/                    Spring Boot API
  src/main/java/com/admitflow/
    AdmitFlowApplication.java
    config/                 SecurityConfig (health permit-all, rest authenticated)
    invoice/                InvoiceController / InvoiceService / InvoiceRepository / Invoice (entity)
    customer/               CustomerController / CustomerService / CustomerRepository / Customer
    tax/                    TaxController / TaxService / TaxRateRepository / TaxRate
    numbering/              NumberingController / NumberingService / NumberSequenceRepository / NumberSequence
    auth/                   AuthController / AuthService / AppUserRepository / AppUser
  src/main/resources/db/migration/
    V1__init.sql            day-one placeholder (no domain tables yet — see below)
  src/test/java/            JUnit + Testcontainers (real PostgreSQL 16)
frontend/                   React + TypeScript (Vite)
.github/workflows/ci.yml    backend tests + frontend build on every push
README.md                   this file
```

> The five domain packages are **day-one scaffolds**: each contains a controller,
> service, repository, and entity class with TODOs, but no business logic and no
> invented schema. When the team agrees a module's fields, annotate its entity,
> add a `V2__…sql` Flyway migration for its table(s), and make its repository
> extend `JpaRepository<Entity, Long>`.
