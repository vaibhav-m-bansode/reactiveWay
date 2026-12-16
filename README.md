# ReactiveWay — Reactive REST API with Spring WebFlux

A small Java 21 project for learning reactive request handling with Spring WebFlux, Project Reactor, and PostgreSQL through R2DBC.

The goal is to understand the complete path from an HTTP request to a reactive database operation and back—not simply to replace every return type with `Mono` or `Flux`.

> **Status: Learning project / work in progress.** The repository is an exploration of reactive programming. Do not assume every flow is production-ready or fully tested.

## Current functionality

The current API exposes basic user operations:

| Method | Endpoint | Response | Purpose |
|---|---|---|---|
| GET | `/api/v1/users/{id}` | `Mono<UserResponse>` | Fetch one user |
| GET | `/api/v1/users` | `Flux<UserResponse>` | Stream users as Server-Sent Events |
| POST | `/api/v1/users` | `Mono<ResponseEntity<UserResponse>>` | Create a user |

The collection endpoint uses `text/event-stream` and currently delays elements for demonstration.

## Request and data flow

```mermaid
flowchart LR
  Client --> HTTP[HTTP request]
  HTTP --> Netty[Reactor Netty server]
  Netty --> Handler[WebFlux controller]
  Handler --> Service[Reactive service]
  Service --> Repo[ReactiveCrudRepository]
  Repo --> R2DBC[R2DBC driver]
  R2DBC --> DB[(PostgreSQL)]
  DB --> R2DBC
  R2DBC --> Service
  Service --> Handler
  Handler --> Client
```

This is a conceptual flow: reactive execution is signal-driven and should not be described as a fixed one-request/one-thread pipeline. Netty event loops handle I/O, while Reactor operators compose asynchronous work. A `Mono` or `Flux` represents a publisher; it does not, by itself, guarantee that arbitrary blocking work becomes asynchronous.

## Technology stack

- Java 21
- Spring Boot 4
- Spring WebFlux
- Project Reactor (`Mono`, `Flux`)
- Reactor Netty
- Spring Data R2DBC
- PostgreSQL R2DBC driver
- Maven

## Run locally

Prerequisites: JDK 21 and PostgreSQL.

1. Clone:
   ```bash
   git clone https://github.com/vaibhav-m-bansode/reactiveWay.git
   cd reactiveWay
   ```
2. Configure the R2DBC connection in `src/main/resources/application.yaml`.
3. Ensure PostgreSQL is running and the expected database/schema exists.
4. Start:
   ```bash
   ./mvnw spring-boot:run
   ```
   On Windows, use `mvnw.cmd spring-boot:run`.

## Concepts being explored

- How WebFlux dispatches requests through Reactor Netty.
- How `Mono` and `Flux` compose publisher pipelines.
- How R2DBC differs from blocking JDBC.
- How to handle empty results and duplicate-key errors reactively.
- How streaming responses differ from collecting a complete list.
- Why blocking calls must not run on event-loop threads.

## Next steps

- [ ] Verify schema and entity mappings against the PostgreSQL table.
- [ ] Add tests for create, lookup, missing users, and duplicate users.
- [ ] Add validation and consistent error responses.
- [ ] Verify SSE behaviour with multiple records and client disconnects.
- [ ] Review reactive auditing and timestamp population.
- [ ] Add a reproducible local database setup and API examples.

## Author

**Vaibhav Bansode** · Java backend development

[GitHub profile](https://github.com/vaibhav-m-bansode)
