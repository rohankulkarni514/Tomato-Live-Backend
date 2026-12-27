# 🍅 Tomato Live Backend

## Overview

Tomato Live is a production-ready food delivery backend inspired by Zomato. It provides secure authentication, role-based authorization, order lifecycle management, rider dispatch, payment processing, and AI-powered customer support.

---

# Features

- JWT Authentication
- Role-Based Authorization (Admin, Customer, Restaurant, Rider)
- Customer Management
- Restaurant Management
- Rider Management
- Food Order Management
- Order State Machine
- Rider Dispatch
- Live Rider Tracking
- Payment Webhook (Mock)
- Idempotent Payment Processing
- AI Customer Support
- Swagger API Documentation

---

# Tech Stack

- Java 21
- Spring Boot 3
- Spring Security
- Spring Data JPA
- PostgreSQL
- JWT
- Maven
- Swagger / OpenAPI

---

# Project Structure

- Authentication Module
- Customer Module
- Restaurant Module
- Rider Module
- Offer Module
- Order Module
- Payment Module
- Support Module

---

# Setup

## 1. Clone Repository

```bash
git clone https://github.com/rohankulkarni514/Tomato-Live-Backend.git
cd Tomato-Live-Backend
```

## 2. Configure Environment Variables

Create the following environment variables:

```text
SPRING_DATASOURCE_URL=
SPRING_DATASOURCE_USERNAME=
SPRING_DATASOURCE_PASSWORD=

JWT_SECRET=
JWT_EXPIRATION=86400000
```

## 3. Run

```bash
mvn spring-boot:run
```

---

# API Documentation

Local

```
http://localhost:8080/swagger-ui/index.html
```

Live

```
https://tomato-live-backend-vmuu.onrender.com/swagger-ui/index.html
```

---

# Test Login

There are no default users.

Create a user using:

```
POST /api/auth/register
```

Then login using

```
POST /api/auth/login
```

---

# AI Usage Log

AI (ChatGPT) was used to:

- Review project architecture
- Explain Spring Security concepts
- Debug deployment issues
- Improve API documentation

All implementation, integration, debugging, and testing were completed and verified by the author.

---

# Future Improvements

- Redis Caching
- Kafka Event Streaming
- WebSockets
- Google Maps ETA
- Stripe/Razorpay Integration
- Docker + Kubernetes
- CI/CD Pipeline

---

# Author

**Rohan Girish Kulkarni**