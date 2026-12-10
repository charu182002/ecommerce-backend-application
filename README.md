# E-Commerce Backend

A RESTful E-Commerce Backend built using **Spring Boot** that provides secure JWT authentication, role-based authorization, Redis caching, product management, order processing, Apache Kafka integration with email notifications, Swagger API documentation, Docker containerization, MySQL database integration, JUnit testing, and AWS deployment using EC2 and S3.

---

## Features

- JWT Authentication
- Role-Based Authorization (ADMIN / USER)
- Product CRUD APIs
- Product Search & Filtering
- Pagination Support
- Product Review APIs
- Order Processing APIs
- Idempotent Order Creation
- Apache Kafka Producer & Consumer
- Email Notifications for Order Events
- Redis Caching
- Unit Testing with JUnit & Mockito
- Swagger/OpenAPI Documentation
- Docker Containerization
- MySQL Database Integration
- AWS EC2 Deployment
- Amazon S3 Product Image/File Storage
- Dockerized Cloud Deployment

---

## Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)
- Spring Cache

### Security
- JWT Authentication
- BCrypt Password Encoding

### Database
- MySQL
- Redis

### Messaging
- Apache Kafka

### Testing
- JUnit 5
- Mockito

### Documentation
- Swagger / OpenAPI

### Build Tool
- Maven

### Cloud & Deployment
- AWS EC2
- Amazon S3
- AWS IAM
- Docker
- Docker Compose

---

## Project Structure

```text
src
├── controller
├── dto
├── entity
├── kafka
│   ├── KafkaProducerService
│   └── KafkaConsumerService
├── repository
├── security
├── service
├── spec
├── test
│   └── ProductServiceTest
└── resources
```

---

## REST APIs

### Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Authenticate user and generate JWT |

---

### Products

| Method | Endpoint | Access |
|--------|----------|--------|
| GET | `/api/products` | Public |
| GET | `/api/products/{id}` | Public |
| GET | `/api/products/search` | Public |
| POST | `/api/products` | ADMIN |
| PUT | `/api/products/{id}` | ADMIN |
| DELETE | `/api/products/{id}` | ADMIN |

---

### Product Reviews

| Method | Endpoint |
|--------|----------|
| POST | `/api/products/review` |

---

### Orders

| Method | Endpoint |
|--------|----------|
| POST | `/api/orders` |
| GET | `/api/orders/{orderNo}` |

---
### Idempotent Order Creation

Order creation supports idempotency using a unique `Idempotency-Key` request header.

```http
Idempotency-Key: test-123

## Role-Based Access

| User Role | Permissions |
|-----------|-------------|
| Public | Register, Login, View Products, Search Products |
| USER | Place Orders, Add Product Reviews |
| ADMIN | Create Products, Update Products, Delete Products |

---

## Kafka Event Flow

```text
Create Order
     │
     ▼
Save Order in MySQL
     │
     ▼
Publish Event to Kafka
     │
     ▼
Kafka Consumer Receives Event
     │
     ▼
Send Email Notification
     │
     ▼
Logs Order Created Message
```

---

## Redis Cache Flow

```text
Client Request
      │
      ▼
Check Redis Cache
      │
 ┌────┴────┐
 │         │
Hit       Miss
 │         │
 ▼         ▼
Return   Fetch from MySQL
Data         │
             ▼
      Store in Redis
             │
             ▼
      Return Response
```

---

## Running the Project

### Prerequisites

- Java 17
- Maven
- Docker
- Docker Compose
- MySQL
- Redis

---

### Clone the Repository

```bash
git clone https://github.com/charu182002/ecommerce-backend.git
cd ecommerce-backend
```

---

## Docker

The project includes Docker and Docker Compose configuration to run the Spring Boot application and its required services.

### Start all Services

```bash
docker-compose up -d
```

### Build Docker Image

```bash
docker build -t ecart .
```

### Run Docker Container

```bash
docker run -p 8080:8080 ecart
```

---

### Configure Database

Update your configuration in:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecart
spring.datasource.username=root
spring.datasource.password=root

spring.data.redis.host=localhost
spring.data.redis.port=6379

spring.kafka.bootstrap-servers=localhost:9092
```

---

### Build the Project

```bash
mvn clean install
```

---

### Run the Application

```bash
mvn spring-boot:run
```

Application URL:

```
http://localhost:8080
```

---

## Swagger Documentation

Open:

```
http://localhost:8080/swagger-ui/index.html
```

Swagger provides interactive documentation for all REST APIs.

---

## JWT Authentication

Protected APIs require a JWT access token.

Example:

```http
Authorization: Bearer <JWT_TOKEN>
```

---

## Unit Testing

The project includes unit tests for the service layer using **JUnit 5** and **Mockito**.

### Covered Components

- ProductService
- CRUD operation testing
- Repository mocking using Mockito
- Service layer validation

Run all tests:

```bash
mvn test
```

---

## AWS Deployment

Deployed the Spring Boot E-Commerce Backend on AWS EC2 using Docker and Docker Compose.

### Amazon EC2
- Deployed and ran the containerized Spring Boot application on an AWS EC2 instance.
- Configured the application for cloud deployment.
- Exposed REST APIs through the EC2 public IP.
- Accessed Swagger UI for API documentation and testing.

### Amazon S3
- Integrated Amazon S3 for product image and file storage.
- Configured S3 bucket access for uploading and retrieving product images/files.
- Used the `Uploads/products` location for product-related uploads.

### Deployment Technologies
- AWS EC2
- Amazon S3
- AWS IAM
- Docker
- Docker Compose

## Technologies Demonstrated

- RESTful API Development
- Layered Architecture
- DTO Mapping
- Spring Data JPA
- Dynamic Search using JPA Specifications
- Pagination
- Bean Validation
- JWT Authentication
- Spring Security
- Role-Based Authorization
- Apache Kafka Messaging
- Event-Driven Email Notifications
- Redis Caching with Spring Cache
- Unit Testing using JUnit 5 & Mockito
- Docker & Docker Compose
- Swagger/OpenAPI Documentation
- MySQL Integration
- Database Indexing for Query Optimization

---

## Author

**Charumathi P**

Java Backend Developer

**LinkedIn**  
https://www.linkedin.com/in/charumathi-p-a167b221b

**GitHub**  
https://github.com/charu182002
