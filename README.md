# Moniepoint Merchant Analytics API

A REST API that analyzes merchant activity data and exposes key business insights for Moniepoint's Growth & Intelligence team.

---

## What Does This Do?

Moniepoint merchants interact with multiple products every day — they process POS transactions, sell airtime, pay bills, accept card payments, manage inventory, save funds, and go through KYC verification. All of these activities are logged.

This API takes a year's worth of those activity logs, loads them into a database, and makes the data accessible through simple endpoints that answer key business questions like:

- Which merchant processed the most money?
- How many merchants were active each month?
- Which products are most widely adopted?
- How many merchants completed KYC verification?
- Which products have the highest failure rates?

---

##  Built With

- **Java / Spring Boot** — the core framework powering the API
- **PostgreSQL** — the database storing all merchant activity data
- **Flyway** — automatically sets up and seeds the database on startup
- **Swagger UI** — interactive documentation to explore and test all endpoints

---

## Getting Started

### What You Need First

Before running the project, make sure you have the following installed:

- [Java 17+](https://adoptium.net/)
- [PostgreSQL](https://www.postgresql.org/download/)
- [Maven](https://maven.apache.org/install.html)

### 1. Create the Database

Open your PostgreSQL terminal and run:

```sql
CREATE DATABASE moniepointanalytics;
```

### 2. Add Your CSV Data File

Place your activity data file in the following location inside the project:

```
src/main/resources/data/activities_20240101.csv
```

### 3. Configure the App

Open `src/main/resources/application.properties` and update with your database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/moniepointanalytics
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

> On macOS, your username is typically your Mac username (not "postgres").

### 4. Run the App

```bash
mvn spring-boot:run
```

The app will automatically create the database tables and load the CSV data on first startup. On subsequent restarts, it skips the data loading step.

---

## API Endpoints

All endpoints are available at `http://localhost:8080`

| Endpoint | Description |
|---|---|
| `GET /analytics/top-merchant` | Merchant with the highest total successful transaction amount |
| `GET /analytics/monthly-active-merchants` | Count of unique active merchants per month |
| `GET /analytics/product-adoption` | Unique merchant count per product, sorted highest first |
| `GET /analytics/kyc-funnel` | KYC conversion funnel — merchants at each verification stage |
| `GET /analytics/failure-rates` | Failure rate per product, sorted by rate descending |

### Example Responses

**Top Merchant**
```json
{"merchant_id": "MRC-001234", "total_volume": 98765432.10}
```

**Monthly Active Merchants**
```json
{"2024-01": 8234, "2024-02": 8456, "2024-12": 9102}
```

**Product Adoption**
```json
{"POS": 15234, "AIRTIME": 12456, "BILLS": 10234}
```

**KYC Funnel**
```json
{"documents_submitted": 5432, "verifications_completed": 4521, "tier_upgrades": 3890}
```

**Failure Rates**
```json
[
  {"product": "BILLS", "failure_rate": 5.2},
  {"product": "AIRTIME", "failure_rate": 4.1}
]
```

---

## Interactive Documentation

Once the app is running, visit the Swagger UI to explore and test all endpoints in your browser:

```
http://localhost:8080/swagger-ui.html
```

---

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   ├── controller/       
│   │   ├── service/         
│   │   ├── repository/       
│   │   ├── entity/           
│   │   └── db/migration/     
│   └── resources/
│       ├── data/
│       │   └── activities_20240101.csv   
│       ├── db/migration/
│       │   └── V1__create_tables.sql    
│       └── application.properties
```

---

## Data Schema

The CSV file contains merchant activity records with the following fields:

| Field | Type | Description |
|---|---|---|
| `event_id` | UUID | Unique event identifier |
| `merchant_id` | VARCHAR | Merchant identifier (e.g. MRC-000001) |
| `event_timestamp` | TIMESTAMP | When the event occurred |
| `product` | VARCHAR | POS, AIRTIME, BILLS, CARD_PAYMENT, SAVINGS, MONIEBOOK, KYC |
| `event_type` | VARCHAR | Type of activity |
| `amount` | DECIMAL | Transaction amount in NGN |
| `status` | VARCHAR | SUCCESS, FAILED, or PENDING |
| `channel` | VARCHAR | POS, APP, USSD, WEB, or OFFLINE |
| `region` | VARCHAR | Merchant's operating region |
| `merchant_tier` | VARCHAR | STARTER, VERIFIED, or PREMIUM |

---

## Troubleshooting

**CSV file not found on startup**
Ensure the file is placed at `src/main/resources/data/activities_20240101.csv` and rebuild the project (`mvn clean install`).
