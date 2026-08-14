# E-Commerce Backend

A RESTful E-Commerce Backend built using **Spring Boot** that provides secure JWT authentication, role-based authorization, Redis caching, product management, order processing, Apache Kafka integration with email notifications, Swagger API documentation, Docker support, MySQL database integration, and JUnit testing.

---

## Features

- JWT Authentication
- Role-Based Authorization (ADMIN / USER)
- Product CRUD APIs
- Product Search & Filtering
- Pagination Support
- Product Review APIs
- Order Processing APIs
- Apache Kafka Producer & Consumer
- Email Notifications for Order Events
- Redis Caching
- Unit Testing with JUnit & Mockito
- Swagger/OpenAPI Documentation
- Docker Containerization
- MySQL Database Integration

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
- Spring Mail

### Testing
- JUnit 5
- Mockito

### Documentation
- Swagger / OpenAPI

### Build Tool
- Maven

### Containerization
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
