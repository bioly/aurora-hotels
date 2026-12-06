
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
- Mockito
- Spring AI (planned)
- Model Context Protocol (planned)
- Docker (planned)
- Visual Studio Code

## Architecture

The application exposes shared business functionality through
traditional REST APIs and MCP tools.

Business logic remains independent of the communication
protocol and AI provider.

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

## Run the standalone JAR

```bash
mvn clean package
java -jar target/aurora-hotels-0.0.1-SNAPSHOT.jar
```

## Project roadmap

- [x] Phase 1 - Spring Boot foundation
- [ ] Phase 2 - Hotel domain model
- [ ] Phase 3 - Repository and service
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

## Disclaimer

This is an educational project using fictional hotel data.
It is not a production reservation system.
