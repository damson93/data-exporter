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

### 1. Data Management (Customers & Orders)

#### Add New Customer
Creates a new customer record.

Endpoint: `POST /api/v1/management/customers`

```bash
curl -X 'POST' 'http://127.0.0.1:8089/api/v1/management/customers' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phone": "+442079460958",
    "taxNumber": "GB123456789",
    "companyName": "Global Solutions Ltd.",
    "city": "London",
    "street": "Baker Street",
    "streetNumber": "221B",
    "zipCode": "NW1 6XE"
  }'
```

#### Add New Order
Creates a new order associated with an existing customer.

Endpoint: `POST /api/v1/management/orders`

```bash
curl -X 'POST' 'http://127.0.0.1:8089/api/v1/management/orders' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
    "customerId": 1,
    "currency": "USD",
    "customerEmail": "orders@example.com",
    "pickUpPointType": "LOCKER",
    "paymentType": "PAYPAL",
    "orderCost": 499.99,
    "deliveryCost": 15.5,
    "orderStatus": "PROCESSING",
    "trackingNumber": "TRACK123456789",
    "taxNumber": "US987654321",
    "companyName": "Global Logistics Inc.",
    "phone": "+1555123456",
    "paymentStatus": "PAID",
    "dispatchStatus": "SHIPPED",
    "promiseDateSentToClient": "2026-02-01T16:57:11.166Z",
    "deliveryDateSentToClient": "2026-02-01T16:57:11.166Z",
    "city": "New York",
    "street": "5th Avenue",
    "zipCode": "10001"
  }'
```

#### Get Paginated Customers
Retrieves a list of customers with pagination support.

Endpoint: `GET /api/v1/management/customers`

```bash
curl -X 'GET' 'http://127.0.0.1:8089/api/v1/management/customers?page=0&size=20' -H 'accept: */*'
```

#### Get Paginated Orders
Retrieves a list of orders with pagination support.

Endpoint: `GET /api/v1/management/orders`

```bash
curl -X 'GET' 'http://127.0.0.1:8089/api/v1/management/orders?page=0&size=5' -H 'accept: */*'
```

### 2. Export Data

#### Trigger Export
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

#### Check Export Status
Check if the report is still processing or ready for download.

Endpoint: `GET /api/v1/export/status/{uuid}`

```bash
curl -X 'GET'   'http://127.0.0.1:8089/api/v1/export/status/db180292-c479-4c71-a989-23da43593d03'   -H 'accept: */*'
```

#### Download File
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
