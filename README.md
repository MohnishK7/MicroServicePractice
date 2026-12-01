# 🚀 MicroServicePractice

A hands-on **Spring Boot Microservices** project built while following a structured microservices course.

The goal of this project is to understand microservices from the fundamentals to **service communication, service discovery, API Gateway, resilience, and distributed tracing** by implementing each concept practically.

---

# 🏗️ Project Overview

The project is based on an e-commerce-style architecture.

Current services:

```text
                         ┌──────────────────────┐
                         │    Eureka Server     │
                         │       :8761          │
                         │   Service Registry   │
                         └──────────┬───────────┘
                                    │
                           Service Discovery
                                    │
                  ┌─────────────────┴─────────────────┐
                  │                                   │
                  ▼                                   ▼
        ┌──────────────────┐                ┌──────────────────┐
        │  Order Service   │                │ Inventory Service│
        │      :8080       │                │      :8081       │
        │                  │                │                  │
        │ Order Management │──── Feign ───►│ Inventory Mgmt.  │
        └──────────────────┘                └──────────────────┘
```

The architecture will evolve as new concepts from the course are implemented.

---

# 🛠️ Tech Stack

## Backend

- Java 21
- Spring Boot 3.5.6
- Spring Cloud 2025.0.3
- Spring Web
- RestTemplate
- RestClient
- OpenFeign
- Netflix Eureka
- Spring Cloud Gateway
- Resilience4j

## Database

- H2
- PostgreSQL *(if/when introduced later)*

## Observability

- Spring Boot Actuator
- Distributed Tracing
- Jaeger

## Build & Tools

- Maven
- IntelliJ IDEA
- Postman
- Git
- GitHub

---

# 📂 Project Structure

```text
MicroServicePractice/
│
├── eureka-server/
│
├── ecom-order-service/
│
├── ecom-inventory-service/
│
├── README.md
│
└── ...
```

More services/components will be added as the project progresses.

---

# 📚 Course Roadmap

The project follows this sequence:

```text
Microservices
      ↓
Architecture
      ↓
Communication
      ↓
RestTemplate
      ↓
RestClient
      ↓
FeignClient
      ↓
FeignClient Advanced Features
      ↓
RestTemplate vs RestClient vs FeignClient
      ↓
Service Discovery
      ↓
Service Discovery Internals
      ↓
API Gateway
      ↓
Resilience & Fault Tolerance
      ↓
Retry
      ↓
Rate Limiter
      ↓
Circuit Breaker
      ↓
Time Limiter
      ↓
Bulkhead
      ↓
Observability
      ↓
Distributed Tracing
      ↓
Distributed Tracing Implementation
      ↓
Jaeger
```

---

# 📌 Stage 1 — Introduction & Agenda

**Course Timestamp:** `00:00`

### Goal

Understand what will be covered in the microservices journey.

### Tasks

- [x] Understand course roadmap
- [ ] Maintain project roadmap
- [ ] Document important concepts
- [ ] Track implementation progress

### Notes

Use this README as a personal learning log while progressing through the course.

---

# 📌 Stage 2 — What Are Microservices?

**Course Timestamp:** `02:50`

### Goal

Understand the fundamentals of microservices.

### Topics

- What are microservices?
- Why use microservices?
- Monolithic architecture
- Microservices architecture
- Advantages
- Challenges
- Independent services

### Tasks

- [ ] Understand monolithic architecture
- [ ] Understand microservices architecture
- [ ] Understand service boundaries
- [ ] Understand independent deployment
- [ ] Understand advantages and disadvantages

### Personal Notes

```text
Add your own notes here.
```

---

# 📌 Stage 3 — Microservices Architecture

**Course Timestamp:** `30:19`

### Goal

Understand how multiple microservices work together.

### Tasks

- [ ] Understand service boundaries
- [ ] Understand independent services
- [ ] Understand service-to-service communication
- [ ] Understand overall architecture
- [ ] Draw the project architecture

### Current Architecture

```text
Order Service
      │
      ▼
Inventory Service
```

This architecture will evolve throughout the project.

---

# 📌 Stage 4 — Microservices Communication

**Course Timestamp:** `49:35`

### Goal

Understand how one microservice communicates with another.

### Communication Approaches

```text
Order Service
     │
     ├── RestTemplate
     │
     ├── RestClient
     │
     └── FeignClient
              │
              ▼
       Inventory Service
```

### Tasks

- [ ] Understand synchronous communication
- [ ] Understand HTTP communication
- [ ] Understand service-to-service calls
- [ ] Implement first service communication

---

# 📌 Stage 5 — Project Setup & RestTemplate

**Course Timestamp:** `01:13:00`

### Goal

Set up the project and implement communication using `RestTemplate`.

### Tasks

- [ ] Complete project setup
- [ ] Configure Order Service
- [ ] Configure Inventory Service
- [ ] Create REST API
- [ ] Configure RestTemplate
- [ ] Call Inventory Service from Order Service
- [ ] Test using Postman

### Flow

```text
Order Service
      │
      │ RestTemplate
      ▼
Inventory Service
```

### Notes

```text
Add implementation notes here.
```

---

# 📌 Stage 6 — RestClient

**Course Timestamp:** `01:39:57`

### Goal

Learn and implement Spring's `RestClient`.

### Tasks

- [ ] Understand RestClient
- [ ] Configure RestClient
- [ ] Replace/compare RestTemplate implementation
- [ ] Test service-to-service communication
- [ ] Document differences

### Flow

```text
Order Service
      │
      │ RestClient
      ▼
Inventory Service
```

---

# 📌 Stage 7 — FeignClient

**Course Timestamp:** `02:13:16`

### Goal

Implement declarative HTTP communication using OpenFeign.

### Tasks

- [ ] Add OpenFeign dependency
- [ ] Configure Feign
- [ ] Create Feign Client
- [ ] Call Inventory Service
- [ ] Test communication
- [ ] Compare with RestClient

### Flow

```text
Order Service
      │
      │ FeignClient
      ▼
Inventory Service
```

### Example

```java
@FeignClient(name = "ecom-inventory-service")
public interface InventoryClient {

    @GetMapping("/inventory/{id}")
    InventoryResponse getInventory(
            @PathVariable Long id
    );
}
```

---

# 📌 Stage 8 — FeignClient Advanced Features

**Course Timestamp:** `02:41:27`

### Goal

Understand advanced Feign capabilities.

### Tasks

- [ ] Learn Feign configuration
- [ ] Explore request configuration
- [ ] Explore error handling
- [ ] Explore logging
- [ ] Explore advanced Feign features
- [ ] Implement relevant features

### Notes

```text
Add your Feign advanced feature notes here.
```

---

# 📌 Stage 9 — RestTemplate vs RestClient vs FeignClient

**Course Timestamp:** `03:13:04`

### Goal

Understand the differences between the three communication approaches.

| Feature | RestTemplate | RestClient | FeignClient |
|---|---|---|---|
| Style | Imperative | Fluent | Declarative |
| HTTP Client | Yes | Yes | Yes |
| Interface Based | No | No | Yes |
| Boilerplate | Higher | Medium | Lower |
| Readability | Medium | High | High |

### Tasks

- [ ] Compare RestTemplate
- [ ] Compare RestClient
- [ ] Compare FeignClient
- [ ] Understand when to use each
- [ ] Document personal conclusion

### Personal Conclusion

```text
Add what you learned here.
```

---

# 📌 Stage 10 — Service Discovery

**Course Timestamp:** `03:39:16`

### Goal

Understand why service discovery is required in a microservices architecture.

### Eureka

Eureka acts as a **service registry**.

Instead of hardcoding:

```text
http://localhost:8081
```

Order Service can discover Inventory Service through Eureka.

### Architecture

```text
                         ┌──────────────────┐
                         │  Eureka Server   │
                         │      :8761       │
                         └────────┬─────────┘
                                  │
                     ┌────────────┴────────────┐
                     │                         │
                     ▼                         ▼
              Order Service            Inventory Service
                  :8080                      :8081
```

### Tasks

- [x] Create Eureka Server
- [x] Add Eureka Server dependency
- [x] Configure Eureka Server
- [x] Add Eureka Client to Order Service
- [x] Add Eureka Client to Inventory Service
- [ ] Register Order Service
- [ ] Register Inventory Service
- [ ] Verify Eureka Dashboard
- [ ] Use service name instead of hardcoded URL

---

# 📌 Stage 11 — Service Discovery Internals

**Course Timestamp:** `04:07:32`

### Goal

Understand what happens internally when services register and discover each other.

### Topics

- Service registration
- Service discovery
- Eureka registry
- Service instances
- Heartbeats
- Health/status
- Client-side discovery

### Flow

```text
Service Starts
      │
      ▼
Register with Eureka
      │
      ▼
Eureka Registry
      │
      ▼
Another Service Requests Instance
      │
      ▼
Service Discovery
```

### Tasks

- [ ] Understand registration
- [ ] Understand discovery
- [ ] Understand heartbeats
- [ ] Understand service instance information
- [ ] Understand Eureka client behavior

---

# 📌 Stage 12 — API Gateway Big Picture

**Course Timestamp:** `04:36:56`

### Goal

Understand the purpose of an API Gateway.

### Before Gateway

```text
Client
  │
  ├──────► Order Service
  │
  └──────► Inventory Service
```

### After Gateway

```text
Client
   │
   ▼
API Gateway
   │
   ├──────► Order Service
   │
   └──────► Inventory Service
```

### Tasks

- [ ] Understand API Gateway
- [ ] Understand single entry point
- [ ] Understand routing
- [ ] Understand gateway responsibilities
- [ ] Understand relationship between Gateway and Eureka

---

# 📌 Stage 13 — API Gateway Implementation

**Course Timestamp:** `04:56:23`

### Goal

Implement an API Gateway.

### Tasks

- [ ] Create Gateway service
- [ ] Configure Spring Cloud Gateway
- [ ] Configure routes
- [ ] Connect Gateway with Eureka
- [ ] Route Order Service
- [ ] Route Inventory Service
- [ ] Test APIs through Gateway

### Target Architecture

```text
                         ┌──────────────────┐
                         │  Eureka Server   │
                         │      :8761       │
                         └────────┬─────────┘
                                  │
                                  │
Client ─────► API Gateway ─────────┼────► Order Service
                         │        │
                         │        └────► Inventory Service
                         │
                       :8085
```

---

# 📌 Stage 14 — Resilience & Fault Tolerance

**Course Timestamp:** `05:20:28`

### Goal

Understand how microservices handle failures.

### Topics

- Service failure
- Network failure
- Timeout
- Retry
- Circuit breaker
- Rate limiting
- Bulkhead

### Tasks

- [ ] Understand fault tolerance
- [ ] Understand failure scenarios
- [ ] Understand Resilience4j
- [ ] Implement resilience patterns

---

# 📌 Stage 15 — Retry Pattern

**Course Timestamp:** `05:36:40`

### Goal

Automatically retry failed requests when appropriate.

### Flow

```text
Order Service
      │
      ▼
Inventory Service
      │
      X
   Failure
      │
      ▼
    Retry
      │
      ▼
Try Again
```

### Tasks

- [ ] Configure Retry
- [ ] Configure retry attempts
- [ ] Configure wait duration
- [ ] Test failed requests
- [ ] Understand when retry is appropriate

---

# 📌 Stage 16 — Rate Limiter

**Course Timestamp:** `05:56:05`

### Goal

Control how frequently requests are allowed.

### Concept

```text
Client
  │
  ▼
Rate Limiter
  │
  ├── Allowed ───► Service
  │
  └── Rejected
```

### Tasks

- [ ] Understand rate limiting
- [ ] Configure RateLimiter
- [ ] Test request limits
- [ ] Understand use cases

---

# 📌 Stage 17 — Circuit Breaker

**Course Timestamp:** `06:17:36`

### Goal

Prevent continuous calls to an unhealthy service.

### States

```text
CLOSED
   │
   │ Failures
   ▼
OPEN
   │
   │ After wait
   ▼
HALF-OPEN
   │
   ├── Success → CLOSED
   │
   └── Failure → OPEN
```

### Tasks

- [ ] Understand Circuit Breaker
- [ ] Configure Circuit Breaker
- [ ] Configure failure threshold
- [ ] Configure wait duration
- [ ] Implement fallback
- [ ] Test service failure

---

# 📌 Stage 18 — Time Limiter

**Course Timestamp:** `06:41:18`

### Goal

Prevent requests from waiting indefinitely.

### Flow

```text
Request
   │
   ▼
Time Limiter
   │
   ├── Completes in time → Success
   │
   └── Takes too long → Timeout
```

### Tasks

- [ ] Understand TimeLimiter
- [ ] Configure timeout
- [ ] Test slow service
- [ ] Handle timeout

---

# 📌 Stage 19 — Bulkhead

**Course Timestamp:** `07:10:03`

### Goal

Prevent one failing/slow operation from consuming all available resources.

### Concept

```text
                Application
                    │
        ┌───────────┴───────────┐
        │                       │
   Resource Pool A         Resource Pool B
        │                       │
     Service A              Service B
```

### Tasks

- [ ] Understand Bulkhead
- [ ] Configure Bulkhead
- [ ] Test resource isolation
- [ ] Understand use cases

---

# 📌 Stage 20 — Observability

**Course Timestamp:** `07:42:00`

### Goal

Understand how to monitor and troubleshoot distributed systems.

### Topics

- Logs
- Metrics
- Traces
- Application health
- Monitoring

### Tasks

- [ ] Understand observability
- [ ] Understand logs
- [ ] Understand metrics
- [ ] Understand traces
- [ ] Understand why observability matters in microservices

---

# 📌 Stage 21 — Distributed Tracing Big Picture

**Course Timestamp:** `07:57:01`

### Goal

Understand how a single request travels through multiple services.

### Example

```text
Client
  │
  ▼
API Gateway
  │
  ▼
Order Service
  │
  ▼
Inventory Service
```

A distributed trace allows us to follow the same request across these services.

### Tasks

- [ ] Understand distributed tracing
- [ ] Understand traces
- [ ] Understand spans
- [ ] Understand request propagation

---

# 📌 Stage 22 — Distributed Tracing Implementation

**Course Timestamp:** `08:13:17`

### Goal

Implement distributed tracing in the application.

### Tasks

- [ ] Configure tracing
- [ ] Configure trace propagation
- [ ] Generate traces
- [ ] Connect traces across services
- [ ] Test complete request flow

---

# 📌 Stage 23 — Distributed Tracing Using Jaeger

**Course Timestamp:** `08:29:00`

### Goal

Use Jaeger to visualize distributed traces.

### Architecture

```text
Client
  │
  ▼
API Gateway
  │
  ▼
Order Service
  │
  ▼
Inventory Service
  │
  ▼
Jaeger
```

### Tasks

- [ ] Set up Jaeger
- [ ] Connect application tracing to Jaeger
- [ ] Generate requests
- [ ] View traces
- [ ] Analyze service latency
- [ ] Understand trace/span relationships

---

# 📊 Overall Progress

Update this section as you progress.

```text
Stage  1  ░░░░░░░░░░░░░░░░░░░░   Introduction
Stage  2  ░░░░░░░░░░░░░░░░░░░░   Microservices
Stage  3  ░░░░░░░░░░░░░░░░░░░░   Architecture
Stage  4  ░░░░░░░░░░░░░░░░░░░░   Communication
Stage  5  ░░░░░░░░░░░░░░░░░░░░   RestTemplate
Stage  6  ░░░░░░░░░░░░░░░░░░░░   RestClient
Stage  7  ░░░░░░░░░░░░░░░░░░░░   FeignClient
Stage  8  ░░░░░░░░░░░░░░░░░░░░   Feign Advanced
Stage  9  ░░░░░░░░░░░░░░░░░░░░   Comparison
Stage 10  ░░░░░░░░░░░░░░░░░░░░   Service Discovery
Stage 11  ░░░░░░░░░░░░░░░░░░░░   Discovery Internals
Stage 12  ░░░░░░░░░░░░░░░░░░░░   Gateway Big Picture
Stage 13  ░░░░░░░░░░░░░░░░░░░░   Gateway Implementation
Stage 14  ░░░░░░░░░░░░░░░░░░░░   Resilience
Stage 15  ░░░░░░░░░░░░░░░░░░░░   Retry
Stage 16  ░░░░░░░░░░░░░░░░░░░░   Rate Limiter
Stage 17  ░░░░░░░░░░░░░░░░░░░░   Circuit Breaker
Stage 18  ░░░░░░░░░░░░░░░░░░░░   Time Limiter
Stage 19  ░░░░░░░░░░░░░░░░░░░░   Bulkhead
Stage 20  ░░░░░░░░░░░░░░░░░░░░   Observability
Stage 21  ░░░░░░░░░░░░░░░░░░░░   Distributed Tracing
Stage 22  ░░░░░░░░░░░░░░░░░░░░   Tracing Implementation
Stage 23  ░░░░░░░░░░░░░░░░░░░░   Jaeger
```

---

# 📝 Personal Learning Notes

Use this section to record things you learn that are important for interviews.

## Important Concepts

```text
Add concepts here.
```

## Interview Questions

```text
Add questions and answers here.
```

## Problems I Faced

```text
Add errors, root causes and solutions here.
```

## Important Commands

```text
Add useful Maven / Docker / Git commands here.
```

---

# 🐛 Problems & Solutions

Keep a record of problems encountered during development.

| Problem | Root Cause | Solution |
|---|---|---|
| Feign startup failure | Spring Boot / Spring Cloud version mismatch | Align Spring Boot `3.5.6` with Spring Cloud `2025.0.3` |
| Service not appearing in Eureka | Eureka configuration/registration issue | Check Eureka Client configuration |
| Inventory `404` | Incorrect endpoint mapping | Verify Controller URL |
| Connection refused | Target service not running | Start the required service |

Add new problems as the project progresses.

---

# 🎯 Final Architecture

By the end of this project, the architecture should demonstrate the concepts covered in the course:

```text
                         ┌─────────────────────┐
                         │   Eureka Server     │
                         │       :8761         │
                         └──────────┬──────────┘
                                    │
                                    │
                            Service Discovery
                                    │
                                    ▼
Client ─────► API Gateway ─────► Order Service
                    │                  │
                    │                  │
                    │                  ▼
                    └────────────► Inventory Service

                    Resilience
                        │
             ┌──────────┼──────────┐
             ▼          ▼          ▼
           Retry   Circuit Breaker  Bulkhead
                        │
                   Time Limiter
                        │
                   Rate Limiter

                    Observability
                        │
                        ▼
                 Distributed Tracing
                        │
                        ▼
                     Jaeger
```
---
# 🚀 Learning Goal

The goal is not only to complete the project, but to understand **why each microservices component exists, how it works internally, and when to use it**.

> Learn → Implement → Break → Debug → Understand → Document
