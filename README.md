# Supplier Management Service

A RESTful backend service for managing suppliers, built with Spring Boot 3.x. Each supplier operation publishes a Kafka event for audit and notification purposes. The service includes JWT-based authentication with OTP email password reset.

## Tech Stack

- Java 17
- Spring Boot 3.3.5
- PostgreSQL 15
- Apache Kafka
- Spring Security + JWT
- OpenAPI 3.0 / Swagger UI
- Docker & Docker Compose
- Maven

## Project Structure

```
src/main/java/com/example/suppliermanagementservice/
├── config/          # Security, CORS, Kafka, Mail configuration
├── controller/      # REST controllers
├── exceptions/      # Global exception handling
├── kafka/           # Kafka producer and event models
├── model/
│   ├── dto/         # Request/Response DTOs
│   ├── entity/      # JPA entities
│   └── enums/       # Enumerations
├── repository/      # Spring Data JPA repositories
├── security/        # JWT filter and service
└── service/         # Business logic
```

## Running with Docker

**Prerequisites:** Docker Desktop installed and running.

```bash
git clone <repository-url>
cd supplier-management-service
docker-compose up --build
```

All services start automatically in the correct order:
- Zookeeper → Kafka → PostgreSQL → Application

The application will be available at: `http://localhost:8080`

**Stop services:**
```bash
docker-compose down

# Stop and remove database volume
docker-compose down -v
```

## Running Locally (without Docker)

**Prerequisites:** Java 17, Maven, Docker (for infrastructure services).

```bash
# Start PostgreSQL, Kafka and Zookeeper
docker-compose up -d zookeeper kafka postgres

# Run the application
mvn spring-boot:run
```

## API Documentation

Swagger UI is available at:

```
http://localhost:8080/api/v1/swagger-ui.html
```

All supplier endpoints require a Bearer JWT token. Use the `/auth/register` and `/auth/authenticate` endpoints to obtain a token, then click **Authorize** in Swagger UI.

## API Endpoints

### Authentication — `/api/v1/auth`

| Method | Path | Description |
|--------|------|-------------|
| POST | `/register` | Register a new user |
| POST | `/authenticate` | Login and receive JWT token |
| POST | `/forgot-password` | Send OTP code to email |
| POST | `/verify-otp` | Verify OTP code |
| POST | `/reset-password` | Reset password |

### Suppliers — `/api/v1/suppliers` *(Bearer token required)*

| Method | Path | Status | Description |
|--------|------|--------|-------------|
| GET | `/` | 200 | Get all suppliers |
| POST | `/add` | 201 | Add a new supplier |
| PUT | `/update/{id}` | 200 | Update an existing supplier |
| GET | `/{id}` | 200 | Get supplier by ID |
| DELETE | `/delete/{id}` | 200 | Delete a supplier |

## Kafka Topics

Each supplier operation publishes an event to the corresponding Kafka topic:

| Topic | Trigger |
|-------|---------|
| `supplier.created` | New supplier added |
| `supplier.updated` | Supplier updated |
| `supplier.retrieved` | Supplier fetched by ID |
| `supplier.deleted` | Supplier deleted |
