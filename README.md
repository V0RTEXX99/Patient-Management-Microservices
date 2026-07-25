# Patient Management Microservices

A cloud-native patient management system built using a microservices architecture with **Spring Boot**, **Docker**, **Apache Kafka**, **PostgreSQL**, **AWS CDK**, and **LocalStack**.

This is a learning project which was made using the help of YouTube tutorials

---

# Project Overview

The application consists of multiple independently deployable microservices that communicate using both synchronous and asynchronous messaging.

## Microservices

### API Gateway

- Entry point for client requests
- Routes requests to backend services
- JWT authentication support

### Authentication Service

- User authentication and authorization
- JWT token generation and validation
- PostgreSQL database

### Patient Service

- Patient CRUD operations
- Publishes events to Kafka
- Consumes Billing Service via gRPC
- PostgreSQL database

### Billing Service

- gRPC server
- Handles billing-related operations

### Analytics Service

- Kafka consumer
- Processes patient events for analytics

---

# Technologies Used

## Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Spring Cloud Gateway
- Hibernate

## Databases

- PostgreSQL

## Messaging

- Apache Kafka

## Communication

- REST APIs
- gRPC

## Cloud & Infrastructure

- AWS CDK
- LocalStack
- Amazon ECS
- Amazon RDS
- AWS MSK
- Application Load Balancer

## DevOps

- Docker
- Docker Compose
- Maven

---

# Project Structure

```
patient-management
│
├── api-gateway
├── auth-service
├── patient-service
├── integration-tests
├── billing-service
├── analytics-service
├── infrastructure
├── docker-compose.yml
└── README.md
```

---

# Features

- Microservices architecture
- JWT Authentication
- API Gateway
- PostgreSQL persistence
- Kafka event streaming
- gRPC communication
- Containerized services
- Infrastructure as Code using AWS CDK
- Local AWS environment using LocalStack

---

# Running the Project

## Clone the repository

```bash
git clone https://github.com/<your-username>/patient-management.git
cd patient-management
```

## Start application dependencies

```bash
docker compose up -d
```

This starts:

- PostgreSQL databases
- Kafka
- Supporting containers

## Build the Infrastructure Module

```bash
cd infrastructure
mvn clean install
mvn exec:java
```

## Deploy to LocalStack

```bash
./localstack-deploy.sh
```

---

# Environment Variables

Create a `.env` file in the project root.

Example:

```env
DB_USERNAME=postgres
DB_PASSWORD=password
JWT_SECRET_KEY=your-secret-key
```

**Never commit your `.env` file or any secrets to GitHub.**

---

# What I Learned

Through this project I gained practical experience with:

- Building distributed microservices with Spring Boot
- Implementing JWT-based authentication
- Developing REST APIs and gRPC services
- Event-driven communication using Apache Kafka
- Managing PostgreSQL databases
- Containerizing applications with Docker
- Writing Infrastructure as Code using AWS CDK
- Deploying cloud resources with LocalStack
- Working with CloudFormation stacks
- Debugging distributed systems
- Managing multiservice applications

---

# ⚠️ Acknowledgements

This project was built while following Chris Blakely's **Java Spring Microservices** tutorial as part of my learning journey.

The overall architecture and implementation are based on the original tutorial, with a few changes. I used this project to understand Spring Boot microservices, Docker, AWS CDK, LocalStack, Kafka, and distributed system design while troubleshooting deployment issues and experimenting with the infrastructure.

## Original Resources

**Tutorial**

https://youtu.be/tseqdcFfTUY

---

# License

This repository is intended for educational purposes. All credit for the original project structure and tutorial goes to the original creator.