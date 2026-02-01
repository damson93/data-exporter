# Data Export Service

A high-performance **Spring Boot** application designed for **asynchronous generation** of reports from large datasets. It supports two main domains: **Customers** and **Orders**, allowing for non-blocking data processing and cloud storage.

## 🚀 Key Features
* **Asynchronous Processing**: Tasks return a unique process UUID immediately, allowing for background report generation.
* **Multi-Format Support**: Export data to **CSV** or **XLSX** (Excel).
* **Cloud Storage**: Automatic upload of generated files to **MinIO** (S3-compatible).
* **Flexible Data Fetching**: Support for dynamic projections, sorting, and localization (PL/EN).

## 🛠 Tech Stack
* **Java 17** & **Spring Boot 3**
* **PostgreSQL 14.6** (with `uuid-ossp` and `pgcrypto` extensions)
* **MinIO** (Object Storage)
* **Liquibase** (Database Versioning)
* **Docker & Docker Compose**

---

## 🏗 Infrastructure Setup

The environment is fully containerized. To start the database, MinIO storage, and automated schema initialization, run:

```bash
docker-compose up -d
```

Access Points:
PostgreSQL: localhost:5432 (db: local, schema: data_exporter)

MinIO Console: http://localhost:9001 (Credentials: adminKey / secretPassword123)

Swagger UI: http://localhost:8089/swagger-ui.html

## 📑 API Reference

### 1. Trigger Export
Starts an asynchronous export process and returns a uuid.

Endpoint: `POST /api/v1/export/{exportSource}`

Available Types: `CUSTOMERS`, `ORDERS`

```bash
curl -X 'POST'   'http://127.0.0.1:8089/api/v1/export/CUSTOMERS'   -H 'accept: */*'   -H 'Content-Type: application/json'   -d '{
    "reportName": "customers_report",
    "fileFormat": "CSV",
    "sortBy": "creation_date",
    "sortDirection": "desc",
    "projection": [],
    "language": "PL"
  }'
```

* `fileFormat`: CSV or XLSX
* `sortBy` / `sortDirection`: (Optional) Sorting logic
* `projection`: (Optional) List of specific columns to export
* `language`: Header translation (PL or EN)

### 2. Check Export Status
Check if the report is still processing or ready for download.

Endpoint: `GET /api/v1/export/status/{uuid}`

```bash
curl -X 'GET'   'http://127.0.0.1:8089/api/v1/export/status/db180292-c479-4c71-a989-23da43593d03'   -H 'accept: */*'
```

### 3. Download File
Downloads the generated file directly from the storage.

Endpoint: `GET /api/v1/export/download/{uuid}`

```bash
curl -X 'GET'   'http://127.0.0.1:8089/api/v1/export/download/db180292-c479-4c71-a989-23da43593d03'   -H 'accept: */*'
```

## 🧪 Development & Testing
The project uses Testcontainers for integration tests.

```bash
./mvnw clean install
```

## 🧹 Troubleshooting
If the database fails to initialize (e.g., missing schema), clear the Docker volumes:

```bash
docker-compose down -v
rm -rf ~/.pgdata-data-exporter-*
docker-compose up -d
```
