# Fintech Payment Reconciliation System

Backend-first reconciliation system for matching bank transactions and fintech payment transactions with configurable rules.

## Architecture
- **Backend:** Java 21, Spring Boot 3, Spring Data JPA, PostgreSQL, JSONB payload storage, OpenAPI/Swagger.
- **Frontend:** Vue 3 + Vite + Axios.
- **Rule Engine:** Strategy pattern evaluators for amount, reference, timestamp tolerance, and custom field mapping.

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
