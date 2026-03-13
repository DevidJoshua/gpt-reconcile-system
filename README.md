# Fintech Payment Reconciliation System

Backend-first reconciliation system for matching bank transactions and fintech payment transactions with configurable rules.

## Architecture
- **Backend:** Java 21, Spring Boot 3, Spring Data JPA, PostgreSQL, JSONB payload storage, OpenAPI/Swagger.
- **Frontend:** Vue 3 + Vite + Axios.
- **Rule Engine:** Strategy pattern evaluators for amount, reference, timestamp tolerance, and custom field mapping.

## SQL Database Setup & Seed
The backend now ships with SQL-first setup files:
- `backend/src/main/resources/schema.sql` → creates all reconciliation tables + indexes.
- `backend/src/main/resources/data.sql` → inserts a seeded batch, bank/payment transactions, and default rules.

### Start PostgreSQL quickly
```bash
cd backend
docker compose up -d
```

### Seed behavior
`spring.sql.init.mode=always` executes `schema.sql` and `data.sql` on app startup. Seed IDs are fixed and idempotent via `ON CONFLICT DO NOTHING`.

You can verify seeded data manually:
```sql
SELECT id, batch_name FROM reconciliation_batch;
SELECT id, source_type, payload FROM transaction_record WHERE batch_id = 1001;
SELECT id, rule_type, rule_config FROM reconciliation_rule WHERE batch_id = 1001;
```

## Backend Setup
```bash
cd backend
mvn spring-boot:run
```

Default DB config in `backend/src/main/resources/application.yml`:
- `jdbc:postgresql://localhost:5432/reconciliation_db`
- user/password: `postgres/postgres`

### Swagger
- http://localhost:8080/swagger-ui.html

### APIs
- `POST /batches`
- `POST /batches/{id}/transactions/bank`
- `POST /batches/{id}/transactions/payment`
- `POST /batches/{id}/transactions/upload-file` (multipart + `sourceType=BANK|PAYMENT`)
- `POST /batches/{id}/rules`
- `POST /batches/{id}/reconcile`
- `GET /batches/{id}/results`
- `GET /batches/{id}/settlement`

## Frontend Setup
```bash
cd frontend
npm install
npm run dev
```
UI runs on http://localhost:5173

## Example User Flow
1. Create a batch on **Batches** page.
2. Upload bank/payment transactions on **Upload Transactions**.
3. Add rules on **Rules** page.
4. Run reconciliation on **Reconcile** page.
5. Review output on **Results** and **Settlement** pages.
