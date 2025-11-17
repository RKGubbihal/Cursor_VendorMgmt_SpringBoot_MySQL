# Vendor Management API

A Spring Boot REST API CRUD project for Vendor Management using MySQL.

## Technologies Used

- Spring Boot 3.3.0
- Java 21
- MySQL 8.0
- Spring Data JPA
- Maven
- Lombok

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/vendormanagement/
│   │       ├── VendorManagementApplication.java
│   │       ├── controller/
│   │       │   └── VendorController.java
│   │       ├── service/
│   │       │   └── VendorService.java
│   │       ├── repository/
│   │       │   └── VendorRepository.java
│   │       ├── dto/
│   │       │   ├── VendorRequestDTO.java
│   │       │   └── VendorResponseDTO.java
│   │       └── entity/
│   │           └── Vendor.java
│   └── resources/
│       └── application.yml
├── Dockerfile
├── docker-compose.yml
└── k8s/
    └── deployment.yaml
```

## Architecture

The project follows a layered architecture:

1. **Controller Layer**: Handles HTTP requests and responses
2. **Service Layer**: Contains business logic
3. **Repository Layer**: Manages database communication
4. **DTO Layer**: Data Transfer Objects for request/response
5. **Entity Layer**: JPA entities representing database tables

**Data Flow**: `Client → Controller → Service → DTO → Repository → Database`

## REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/vendor` | Create a new vendor |
| GET | `/vendor/{id}` | Get vendor by ID |
| GET | `/vendor` | Get all vendors |
| PUT | `/vendor/{id}` | Update vendor |
| DELETE | `/vendor/{id}` | Delete vendor |

## Setup Instructions

### Prerequisites

- Java 21
- Maven 3.6+
- MySQL 8.0
- Docker (optional, for containerized deployment)

### Local Development

1. **Configure Database**

   Update `src/main/resources/application.yml` with your MySQL credentials:
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/vendor_management_db
       username: root
       password: root
   ```

2. **Create Database**

   ```sql
   CREATE DATABASE vendor_management_db;
   ```

3. **Build and Run**

   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

   The API will be available at `http://localhost:8080`

### Docker Deployment

1. **Build and Run with Docker Compose**

   ```bash
   docker-compose up -d
   ```

   This will start both MySQL and the Spring Boot application.

2. **Stop Services**

   ```bash
   docker-compose down
   ```

### Kubernetes Deployment

1. **Create Secret and Deploy**

   ```bash
   kubectl apply -f k8s/deployment.yaml
   ```

2. **Check Deployment Status**

   ```bash
   kubectl get deployments
   kubectl get services
   kubectl get pods
   ```

## Testing with Postman

### Create Vendor (POST)

```
POST http://localhost:8080/vendor
Content-Type: application/json

{
  "name": "ABC Corporation",
  "email": "contact@abccorp.com",
  "phone": "+1-234-567-8900",
  "address": "123 Main Street",
  "city": "New York",
  "state": "NY",
  "country": "USA",
  "zipCode": "10001"
}
```

### Get Vendor by ID (GET)

```
GET http://localhost:8080/vendor/1
```

### Get All Vendors (GET)

```
GET http://localhost:8080/vendor
```

### Update Vendor (PUT)

```
PUT http://localhost:8080/vendor/1
Content-Type: application/json

{
  "name": "ABC Corporation Updated",
  "email": "contact@abccorp.com",
  "phone": "+1-234-567-8900",
  "address": "456 Updated Street",
  "city": "New York",
  "state": "NY",
  "country": "USA",
  "zipCode": "10001"
}
```

### Delete Vendor (DELETE)

```
DELETE http://localhost:8080/vendor/1
```

## Database Schema

The `vendors` table is automatically created by Hibernate with the following structure:

- `id` (BIGINT, Primary Key, Auto Increment)
- `name` (VARCHAR, Not Null)
- `email` (VARCHAR, Not Null, Unique)
- `phone` (VARCHAR, Not Null)
- `address` (VARCHAR, Not Null)
- `city` (VARCHAR, Not Null)
- `state` (VARCHAR, Not Null)
- `country` (VARCHAR, Not Null)
- `zipCode` (VARCHAR, Not Null)

## Notes

- The application uses JPA with `ddl-auto: update` to automatically create/update the database schema
- Email addresses must be unique
- All fields are required for vendor creation/update
- The API returns appropriate HTTP status codes (200, 201, 204, 404, etc.)

