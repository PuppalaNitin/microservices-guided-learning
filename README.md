
---

## Day-by-Day Learning Journey

### Day 1 — Two Independent Services
- Created `user-service` (port 8081) and `order-service` (port 8082)
- Learned that microservices are separate processes, not just packages
- Each service owns its own data exclusively

### Day 2 — API Contracts, DTOs & Clean Communication
- Introduced `ApiResponse<T>` wrapper for standardized responses
- Created DTOs to decouple internal entities from external APIs
- Implemented specific error handling with `@ControllerAdvice`
- Externalized configuration using `application.properties`

### Day 3 — Service Discovery & API Gateway
- Built **Eureka Server** (port 8761) for service registration
- Built **API Gateway** (port 8080) as single entry point
- Added **Payment Service** (port 8083) with in-memory `ConcurrentHashMap`
- Learned database ownership as an architectural concept

### Day 4 — Resilience Concepts (Theory)
- Understood timeouts, retries, circuit breakers, and fallbacks
- Learned about cascading failures in distributed systems
- Fixed `ResourceAccessException` with `GlobalExceptionHandler`
- Fixed `ParameterizedTypeReference` for `ApiResponse<PaymentResponse>`

### Day 5 — Direct Service-to-Service Communication
- Implemented `RestClient` in Order Service to call User Service
- Built `UserClient` class to encapsulate HTTP communication
- Used hard-coded URL `http://localhost:8081` initially
- Learned that network calls are not method calls

### Day 6 — Service Discovery & Dynamic Routing
- Replaced hard-coded URLs with `lb://USER-SERVICE`
- Added `@LoadBalanced` to `RestClient.Builder`
- Services find each other via Eureka instead of fixed addresses
- Gateway routes configured in `application.properties`

### Day 7 — Centralized Configuration
- Built **Config Server** (port 8888) reading from Git repository
- Moved environment-specific settings out of Java code
- Used Spring Profiles (`dev`, `test`, `default`)
- Services fetch config at startup via `spring.config.import`

### Day 8 — Resilience & Fault Tolerance
- Added **Resilience4j** to Order Service
- Implemented `@CircuitBreaker` around `UserClient.getUser()`
- Implemented `@Retry` for transient failures
- Implemented **Fallback** returning degraded `UserResponse`
- Built `ResilienceTestController` to observe `CLOSED/OPEN/HALF-OPEN` states
- Added Actuator health indicators for circuit breakers

---

## Prerequisites

- Java 17+
- Maven 3.9+
- Spring Tool Suite (STS) or IntelliJ IDEA
- Postman (for testing)
- Git Bash (for version control)

---

## Startup Order

> **Important:** Always start infrastructure services before business services.

| Order | Service | Port | Command |
|-------|---------|------|---------|
| 1 | Config Server | 8888 | `mvn spring-boot:run` |
| 2 | Eureka Server | 8761 | `mvn spring-boot:run` |
| 3 | API Gateway | 8080 | `mvn spring-boot:run` |
| 4 | User Service | 8081 | `mvn spring-boot:run` |
| 5 | Order Service | 8082 | `mvn spring-boot:run` |
| 6 | Payment Service | 8083 | `mvn spring-boot:run` |

**With Spring Profiles (e.g., dev):**
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
