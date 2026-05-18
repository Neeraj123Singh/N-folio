# N-Folio

Monorepo for a portfolio platform with a **Kotlin/Spring Boot** API, **Apache Cassandra** persistence, **Angular 19** public site (SSR + PWA), **Cypress** UI tests, **Gradle/JUnit** API tests, and **AWS CDK** for static hosting.

## Layout

| Path | Purpose |
|------|---------|
| `backend/` | REST API: JWT admin auth, résumé entities, GitHub integration, image compression, doc conversion stubs |
| `frontend/` | Angular app: SEO helpers, PWA, lazy routes, tools + contact + gamified experience |
| `infra/` | AWS CDK: S3 + CloudFront (OAC) for the browser bundle |

## Docker (full stack)

From the repo root:

```bash
docker compose up --build
```

Then open **http://localhost:3000** (nginx serves the Angular build and proxies `/api` to the API on port 8080). Cassandra is exposed on **9042** for tooling.

## Quick start (local dev)

### Cassandra

Run a node (Docker example):

```bash
docker run --name nfolio-cassandra -p 9042:9042 -e "JVM_OPTS=-Xms512M -Xmx512M" -d cassandra:5.0
# Then: cqlsh localhost 9042 -e "CREATE KEYSPACE nfolio WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};"
```

### API

> **JDK:** Gradle **9.1.x** + Kotlin **2.3.x** keep builds working on **JDK 25** as well as LTS JDKs.

```bash
cd backend
./gradlew bootRun
# Expects Cassandra on 127.0.0.1:9042, keyspace `nfolio` (see application.yml). Admin: admin / changeme unless overridden.
```

### Web

```bash
cd frontend
npm start
# Dev build swaps in environment.development.ts → API base http://localhost:8080
```

### Tests

Backend integration tests use **Testcontainers** (Cassandra). They run when Docker is available; otherwise they are **skipped** (`disabledWithoutDocker = true` on the test base class).

```bash
cd backend && ./gradlew test
cd frontend && npm test -- --no-watch --browsers=ChromeHeadless   # if headless Chrome available
cd frontend && npm run e2e   # expects `npm start` or set baseUrl; stubs API via Cypress intercepts
```

### AWS CDK

```bash
cd infra
npm test
npx cdk synth
# Uncomment `env` in bin/infra.ts before `cdk deploy`
```

Sync the Angular **browser** output to the bucket emitted in stack outputs (`aws s3 sync frontend/dist/frontend/browser s3://...`). For **SSR**, run the Node server in a container behind a load balancer and adjust CDK accordingly.

## Mobile

The PWA manifest and icons are under `frontend/public/`. A future **Capacitor** or **Ionic** shell can wrap the same Angular build.

## Security notes

- Set strong `NFOLIO_JWT_SECRET`, `NFOLIO_ADMIN_PASSWORD`, and lock down Cassandra auth in real deployments (`cassandra.yaml` + network policy).
- `@AllowFiltering` queries for slug lookups are fine for tiny portfolios; for scale, model slug as partition key or maintain a lookup table.
- Public tool endpoints should get rate limiting and virus scanning before accepting arbitrary uploads in production.
