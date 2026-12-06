
# Aurora Hotels

A hands-on software engineering project demonstrating how to
build a modern hotel discovery and booking application using
Java, Spring Boot, Spring AI and Model Context Protocol (MCP).

## Project objectives

- Learn modern Java and Spring Boot.
- Apply SOLID principles and clean architecture.
- Build REST APIs and MCP tools.
- Integrate the application with AI clients.
- Practice automated testing and production readiness.

## Technology stack

- Java 21 LTS
- Spring Boot 3.5.12
- Maven
- Spring MVC
- JUnit 5
- AssertJ
- Mockito
- Spring AI (planned)
- Model Context Protocol (planned)
- Docker (planned)
- Visual Studio Code

## Architecture

The application will expose shared business functionality
through traditional REST APIs and MCP tools.

    REST API (planned)     MCP tools (planned)
             |                    |
             +---------+----------+
                       |
                  HotelService
                       |
                 HotelRepository
                       |
             InMemoryHotelRepository
                       |
                Immutable catalogue

Business logic remains independent of communication
protocols, persistence implementations and AI providers.

## Current functionality

- Spring Boot application with embedded Tomcat.
- REST application health endpoint.
- Immutable Hotel domain model.
- Domain validation using compact record constructors.
- Monetary values represented using BigDecimal and Currency.
- Immutable catalogue of five fictional hotels.
- Repository abstraction and in-memory implementation.
- Constructor-based dependency injection.
- Hotel discovery business service.
- Case-insensitive country and city search.
- Partial destination matching.
- Hotel lookup using Optional.
- Unit, Mockito, web slice and Spring integration tests.

## Business operations

HotelService currently supports:

| Method | Description |
|--------|-------------|
| findAll() | Retrieve all hotels |
| search(destination) | Search by country or city |
| findById(id) | Retrieve a hotel by ID |

Hotel operations are currently available at the Java service
layer. REST and MCP adapters will be introduced later.

## Sample hotels

| ID | Hotel | Country | City | Nightly rate |
|----|-------|---------|------|--------------|
| H001 | Aurora Bali | Indonesia | Ubud | 350 USD |
| H002 | Aurora Phuket | Thailand | Phuket | 280 USD |
| H003 | Aurora Bangkok | Thailand | Bangkok | 210 USD |
| H004 | Aurora Tokyo | Japan | Tokyo | 420 USD |
| H005 | Aurora Alps | Switzerland | Zermatt | 550 USD |

## Prerequisites

- Java 21 or compatible newer JDK
- Maven
- Git

## Build and test

```bash
mvn clean verify
```

## Run the application

```bash
mvn spring-boot:run
```

## Verify application health

```bash
curl -i http://127.0.0.1:8080/api/health
```

## Run domain tests

```bash
mvn -Dtest=HotelTest,SampleHotelsTest test
```

## Run repository and service tests

```bash
mvn -Dtest=InMemoryHotelRepositoryTest,HotelServiceTest test
```

## Run service integration tests

```bash
mvn -Dtest=HotelServiceIntegrationTest test
```

## Run the standalone JAR

```bash
mvn clean package
java -jar target/aurora-hotels-0.0.1-SNAPSHOT.jar
```

## Engineering principles

- Immutable domain objects.
- Stateless business services.
- Constructor-based dependency injection.
- Depend on abstractions rather than implementations.
- Explicit representation of missing values using Optional.
- Keep business logic independent of REST and MCP.
- Prefer simple implementations over premature optimization.
- Test behaviour at the lowest practical level.

## Project roadmap

- [x] Phase 1 - Spring Boot foundation
- [x] Phase 2 - Hotel domain model
- [x] Phase 3 - Repository and service
- [ ] Phase 4 - Hotel REST API
- [ ] Phase 5 - Automated testing
- [ ] Phase 6 - First MCP server
- [ ] Phase 7 - MCP protocol and Inspector
- [ ] Phase 8 - Availability and pricing
- [ ] Phase 9 - Automated MCP testing
- [ ] Phase 10 - ChatGPT integration
- [ ] Phase 11 - Simulated enterprise backend
- [ ] Phase 12 - Interactive hotel UI
- [ ] Phase 13 - Booking operations
- [ ] Phase 14 - Production readiness

## Development workflow

Every completed phase must:

1. Compile successfully.
2. Pass all automated tests.
3. Be manually verified where applicable.
4. Be committed and pushed to GitHub.
5. Have a corresponding Git milestone tag.

## Milestones

| Version | Description |
|---------|-------------|
| v0.1.0 | Spring Boot foundation |
| v0.2.0 | Immutable hotel domain model |
| v0.3.0 | Repository and business service |

## Disclaimer

This is an educational project using fictional hotel data.
It is not a production reservation system.
