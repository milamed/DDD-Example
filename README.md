# DDD Socle - Domain-Driven Design Prototype

A modern Spring Boot 3.3 application demonstrating **Hexagonal Architecture** (Ports & Adapters) combined with **Domain-Driven Design (DDD)** principles. This prototype focuses on order management with clean separation of concerns across distinct modules.

## 🏗️ Architecture Overview

This project follows the **Hexagonal Architecture** pattern, which isolates business logic from external dependencies through the use of ports (interfaces) and adapters (implementations).

```
┌─────────────────────────────────────────────────┐
│              EXTERNAL WORLD                      │
│  (REST Clients, Databases, Message Queues)      │
└──────────────┬──────────────────────────────────┘
               │
        ┌──────▼──────┐
        │   ADAPTERS  │ (Provider Module)
        │  REST, DB   │
        └──────┬──────┘
               │
        ┌──────▼──────────┐
        │     PORTS       │ (Application Module)
        │   Interfaces    │
        └──────┬──────────┘
               │
        ┌──────▼──────────────┐
        │   BUSINESS LOGIC    │ (Domain Module)
        │   Aggregates, VOs   │
        └─────────────────────┘
```

## 📦 Module Structure & Responsibilities

### 1. **Domain Module** (`domain/`)
**Core business logic - the heart of the application**

- **Purpose**: Contains pure domain logic with no framework dependencies
- **Responsibilities**:
  - Define **Aggregates** (Order) - domain entities that enforce business rules
  - Define **Value Objects** (OrderId, CustomerId, Money, Quantity, etc.) - immutable objects representing domain concepts
  - Define **Entities** (OrderItem) - mutable objects with identity within aggregates
  - Define **Enums** (OrderStatus) - domain state representations
  - Define **Ports (SPIs)** - interfaces for secondary adapters (OrderRepository)
  
- **Key Classes**:
  - `Order.java` - Main aggregate managing order creation, items, and state transitions
  - `OrderItem.java` - Entity representing individual order items
  - `OrderId`, `CustomerId`, `ProductId` - Value objects with UUID identity
  - `Money`, `Quantity`, `Discount` - Domain value objects
  - `OrderStatus` - Enum: CREATED, DRAFT, MANUFACTURING, COMPLETED
  - `OrderRepository` - Port interface for persistence

- **Constraints**:
  - ✅ No Spring Framework annotations (pure domain)
  - ✅ No database persistence logic
  - ✅ No REST or HTTP concerns
  - ✅ Enforces business rules and domain invariants

### 2. **Application Module** (`application/`)
**Use cases and orchestration - application services**

- **Purpose**: Implements business use cases and orchestrates domain objects
- **Responsibilities**:
  - Define **Use Case Ports (APIs)** - interfaces that external layers depend on
  - Implement **Application Services** - coordinate domain operations
  - Define **Commands** - input data structures for use cases
  - Manage **Transactional boundaries** - @Transactional annotations
  - Handle **Application-level validation**

- **Key Classes**:
  - `OrderService.java` - Application service implementing order use cases
  - `FindOrderByIdUseCase` - Port for finding orders by ID
  - `CreateNewOrderUseCase` - Port for creating new orders
  - `CreateOrderCommand` - Command record containing order creation parameters

- **Design Patterns**:
  - Use case driven architecture
  - Command objects for input
  - Optional return types for queries
  - Service layer pattern

- **Dependencies**:
  - ✅ Depends on Domain (aggregates, value objects, repository port)
  - ✅ Depends on SPI ports from Domain
  - ❌ Does NOT depend on Provider/Adapter modules

### 3. **Provider Module** (`provider/`)
**Secondary adapters - implementing ports for external services**

- **Purpose**: Adapts domain to external systems (database, APIs, message queues)
- **Responsibilities**:
  - Implement **Repository Port** (OrderRepository) from Domain
  - Provide **Persistence Adapters** - MongoDB integration
  - Define **Entities** for database mapping (OrderEntity, OrderItemEntity)
  - Provide **Mappers** - convert between domain objects and database entities
  - Manage **ORM/database queries**

- **Key Classes**:
  - `OrderPersistenceAdapter.java` - Implements OrderRepository SPI
  - `OrderEntity.java` - MongoDB document representation (@Document)
  - `OrderItemEntity.java` - MongoDB embedded entity
  - `OrderMapper.java` - MapStruct mapper: Order ↔ OrderEntity
  - `OrderItemMapper.java` - MapStruct mapper: OrderItem ↔ OrderItemEntity
  - `OrderMongoRepository.java` - Spring Data MongoDB repository

- **Technologies**:
  - **Spring Data MongoDB** - database access
  - **MapStruct** - compile-time object mapping (no reflection)
  - **Lombok** - reduces boilerplate with @Data, @RequiredArgsConstructor

- **Key Responsibility**: Hide database complexity from domain layer

### 4. **API Module** (`api/`)
**Primary adapters - REST API endpoints**

- **Purpose**: Exposes application functionality via HTTP REST endpoints
- **Responsibilities**:
  - Define **REST Controllers** - handle HTTP requests
  - Provide **API Response DTOs** - format HTTP responses
  - Implement **HTTP request validation**
  - Map HTTP requests to application use cases
  - Manage **HTTP status codes and error responses**

- **Key Classes**:
  - `OrderController.java` - REST endpoints for order operations
    - `GET /api/order/{orderId}` - Find order by ID
    - `POST /api/order` - Create new order

- **Design**:
  - Controllers call Application layer use case ports
  - Request/response bodies mapped from domain objects
  - HTTP status codes: 200 (OK), 201 (CREATED), 404 (NOT FOUND), 500 (ERROR)

- **Dependencies**:
  - ✅ Depends on Application layer (use case ports)
  - ✅ Depends on Domain (aggregates, value objects)
  - ❌ Does NOT depend on Provider module

### 5. **Bootstrap Module** (`bootstrap/`)
**Application entry point and Spring configuration**

- **Purpose**: Bootstraps the Spring Boot application
- **Responsibilities**:
  - Define **Main entry point** - `HexagonalApplication.java`
  - Configure **Component scanning** - enables auto-discovery of Spring beans
  - Configure **Spring Boot properties** - database, logging, server settings
  - Package and run the application as executable JAR

- **Key Files**:
  - `HexagonalApplication.java` - @SpringBootApplication main class
  - `application.yml` - Configuration properties (MongoDB URL, server port, logging)

- **Configuration**:
  ```yaml
  server:
    port: 8080
  
  spring:
    data:
      mongodb:
        uri: mongodb://localhost:27017/orders
        database: orders
    
    application:
      name: ddd-socle
  
  logging:
    level:
      root: INFO
      com.ddd: DEBUG
  ```

## 🔄 Data Flow Example: Creating an Order

```
REST Client
    ↓
[POST /api/order] → OrderController
    ↓
CreateNewOrderUseCase (Application Port)
    ↓
OrderService (Application Service)
    ↓
Order.create() (Domain Aggregate)
    ↓
OrderRepository.save() (Domain Port/SPI)
    ↓
OrderPersistenceAdapter (Provider)
    ↓
OrderEntity ← OrderMapper (MapStruct)
    ↓
OrderMongoRepository.save()
    ↓
MongoDB Database
    ↓
HTTP 201 Created → REST Client
```

## 🛠️ Technology Stack

| Layer | Technology | Purpose |
|-------|-----------|---------|
| **Framework** | Spring Boot 3.3.0 | Application framework |
| **Language** | Java 21 | Programming language |
| **Build Tool** | Maven 3.11.0 | Build automation |
| **Database** | MongoDB | NoSQL document database |
| **Data Access** | Spring Data MongoDB | ORM & query interface |
| **Mapping** | MapStruct 1.5.5 | Object-to-object mapping |
| **Utilities** | Lombok 1.18.32 | Code generation (@Slf4j, @Data, etc.) |
| **Logging** | SLF4J + Logback | Structured logging |

## 🚀 Getting Started

### Prerequisites
- **Java 21** (configured in pom.xml)
- **Maven 3.8+**
- **MongoDB** running on localhost:27017 (configurable in application.yml)
- **VS Code** with Extension Pack for Java (optional)

### Build the Project
```bash
# Clean and install all modules
mvn clean install

# Skip tests for faster builds
mvn clean install -DskipTests
```

### Run the Application

#### Option 1: From VS Code
1. Open `bootstrap/src/main/java/com/ddd/HexagonalApplication.java`
2. Click "Run" above the `main()` method
3. Server starts on http://localhost:8080

#### Option 2: From Terminal
```bash
# Using Maven Spring Boot plugin
mvn spring-boot:run -pl bootstrap

# Or run the JAR directly
java -jar bootstrap/target/bootstrap-0.0.1-SNAPSHOT.jar
```

#### Option 3: Using debug configuration
Create `.vscode/launch.json`:
```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "HexagonalApplication",
            "request": "launch",
            "mainClass": "com.ddd.HexagonalApplication",
            "projectName": "bootstrap"
        }
    ]
}
```
Then press F5 to debug.

## 📝 API Endpoints

### Health Check
```bash
curl http://localhost:8080/actuator/health
```

### Create Order
```bash
curl -X POST http://localhost:8080/api/order \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "550e8400-e29b-41d4-a716-446655440000"
  }'
```

**Response (201 Created):**
```json
{
  "orderId": {
    "value": "a1b2c3d4-e5f6-7890-abcd-ef1234567890"
  },
  "customerId": {
    "value": "550e8400-e29b-41d4-a716-446655440000"
  },
  "items": [],
  "status": "CREATED",
  "creationDate": "2026-01-10T11:23:45"
}
```

### Find Order
```bash
curl http://localhost:8080/api/order/a1b2c3d4-e5f6-7890-abcd-ef1234567890
```

**Response (200 OK):**
```json
{
  "orderId": {
    "value": "a1b2c3d4-e5f6-7890-abcd-ef1234567890"
  },
  "customerId": {
    "value": "550e8400-e29b-41d4-a716-446655440000"
  },
  "items": [],
  "status": "CREATED",
  "creationDate": "2026-01-10T11:23:45"
}
```

## 🎯 Key DDD Concepts Applied

### Value Objects
- **Immutable** objects representing domain concepts
- Equality based on values, not identity
- Examples: OrderId, CustomerId, Money, Quantity

### Aggregates
- **Order** is the aggregate root
- Enforces domain invariants (e.g., orders can't be modified once completed)
- Manages consistency of contained entities (OrderItems)

### Domain Events
- Not yet implemented; would notify external systems of business state changes
- Future enhancement for event sourcing

### Repository Pattern
- **OrderRepository** port in domain layer
- **OrderPersistenceAdapter** implementation in provider layer
- Abstracts persistence details from domain

### Commands
- **CreateOrderCommand** - input to use case
- Separates command (write) operations from queries

## 📚 Project Structure Details

```
ddd-socle/
├── domain/                          # Domain layer (pure business logic)
│   ├── src/main/java/com/ddd/domain/
│   │   ├── customer/
│   │   │   └── valueobjects/        # CustomerId
│   │   ├── order/
│   │   │   ├── aggregate/           # Order (aggregate root)
│   │   │   ├── entity/              # OrderItem
│   │   │   ├── valueobjects/        # OrderId, OrderStatus, etc.
│   │   ├── product/
│   │   │   └── valueobjects/        # ProductId
│   │   ├── shared/
│   │   │   └── valueobjects/        # Money, Quantity, Discount
│   │   └── port/spi/                # OrderRepository port
│   └── pom.xml
│
├── application/                     # Application layer (use cases)
│   ├── src/main/java/com/ddd/application/
│   │   ├── port/                    # Use case interfaces (APIs)
│   │   │   ├── CreateNewOrderUseCase
│   │   │   ├── FindOrderByIdUseCase
│   │   │   └── command/             # Command objects
│   │   └── service/                 # Application services
│   │       └── OrderService
│   └── pom.xml
│
├── provider/                        # Provider/Adapter layer (secondary adapters)
│   ├── src/main/java/com/ddd/provider/
│   │   ├── adapter/                 # Port implementations
│   │   │   └── OrderPersistenceAdapter
│   │   ├── entity/                  # Database entities
│   │   │   ├── OrderEntity
│   │   │   └── OrderItemEntity
│   │   ├── mapper/                  # MapStruct mappers
│   │   │   ├── OrderMapper
│   │   │   └── OrderItemMapper
│   │   └── repository/              # Spring Data repositories
│   │       └── OrderMongoRepository
│   └── pom.xml
│
├── api/                             # API/Adapter layer (primary adapters)
│   ├── src/main/java/com/ddd/api/
│   │   └── rest/                    # REST controllers
│   │       └── OrderController
│   └── pom.xml
│
├── bootstrap/                       # Bootstrap module (application entry point)
│   ├── src/main/java/com/ddd/
│   │   └── HexagonalApplication.java
│   ├── src/main/resources/
│   │   └── application.yml
│   └── pom.xml
│
├── pom.xml                          # Parent pom defining modules and dependencies
└── README.md                        # This file
```

## 🧪 Testing Strategy

Currently no tests are implemented. Recommended test approach:

- **Domain Tests**: Unit tests for aggregates and value objects (no Spring needed)
- **Application Tests**: Integration tests for use cases with mocked repositories
- **Adapter Tests**: Integration tests with embedded MongoDB
- **API Tests**: REST integration tests with TestRestTemplate

Run with:
```bash
mvn test
mvn test -Dtest=OrderServiceTest
```

## 📖 References & Further Reading

- **Hexagonal Architecture**: [Alistair Cockburn](https://alistair.cockburn.us/hexagonal-architecture/)
- **Domain-Driven Design**: [Eric Evans Book](https://www.domainlanguage.com/ddd/)
- **Spring Boot Guides**: [Official Spring Boot Documentation](https://spring.io/guides)
- **MapStruct**: [MapStruct Documentation](https://mapstruct.org/documentation/stable/reference/html/)

## 📝 Notes for Developers

1. **Domain Layer First**: Write domain logic first, then build adapters around it
2. **No Framework in Domain**: Keep domain pure - no @Entity, @Component, @Autowired
3. **Dependency Inversion**: Outer layers depend on inner layer interfaces
4. **Immutable Value Objects**: Use records for simple value objects
5. **Single Responsibility**: Each module has one reason to change


