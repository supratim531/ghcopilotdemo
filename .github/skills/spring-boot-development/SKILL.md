---
name: spring-boot-development
description: "Use when creating or changing Spring Boot APIs, REST endpoints, controllers, services, repositories, DTOs, validation, persistence, or exception handling and the implementation should follow the reference project's layered CRUD conventions."
---

# Spring Boot Development

Use this skill when implementing a new API, endpoint, or feature in a Spring Boot project that should follow the patterns analyzed from this reference project. Its concrete examples come from a Java 17, Spring Boot 3.3 application organized under `com.company.recap3`.

## First: Inspect the Target Project

Before editing, inspect the target project's dependencies, neighboring endpoint, service, repository, DTO/entity, mapper, exception advice, tests, and configuration. Preserve the target's existing package names and behavior. When there is no conflicting established target convention, use the reference patterns below. Do not silently add architecture absent from the reference (such as a response envelope, constructor injection, pagination, a security layer, or a transaction framework). Call out important gaps when they affect the requested feature.

## Architecture and Conventions

The reference separates code into these packages:

| Package | Responsibility |
| --- | --- |
| `controllers` | `@RestController`, route binding, request DTO validation, calling a service, and building `ResponseEntity` status/body. |
| `services` | Service interfaces that expose use-case methods using DTOs and entities. |
| `serviceimpls` | `@Service` implementations; coordinate mappings, repositories, associated entities, and not-found checks. |
| `repositories` | Spring Data JPA interfaces extending `ListCrudRepository`; derived queries, `Sort`, and a native query where needed. |
| `entities` | JPA `@Entity` classes and persistence relationships. |
| `dtos` | Request data plus Jakarta validation constraints; named `<Entity>DTO`. |
| `mappers` | Static conversion helpers backed by a static `ModelMapper` instance. |
| `exceptions`, `exceptionhandlers`, `models` | Custom runtime exception, centralized `@ControllerAdvice`, and shared error response model. |
| `configs` | Explicit framework configuration, currently OpenAPI metadata. |

Controllers use field injection with `@Autowired` and delegate business/persistence work to service interfaces. Implementations use field `@Autowired` as well. This is what the reference does; do not describe it as constructor injection. Methods and classes use PascalCase/camelCase, entity names are singular, and route roots are versioned (`/api/v1/author`, `/api/v1/book`). `AuthorService`/`BookService` are interfaces and `AuthorServiceImpl`/`BookServiceImpl` are implementations.

The reference uses Lombok (`@Data`, `@Builder`, no-args/all-args constructors), Spring Data JPA, ModelMapper, `ResponseEntity`, and Jakarta validation. The app is Java 17 / Spring Boot 3.3.0. Use the existing target dependency versions rather than copying these versions blindly.

## HTTP Contract Observed

- Success bodies are JPA entities serialized directly, not response DTOs or a common success wrapper. DTO-to-entity and reverse mapper methods exist, but controllers do not use response DTOs.
- POST returns `201 CREATED`; GET returns `200 OK`; PUT returns `201 CREATED`; DELETE returns `202 ACCEPTED` with no body.
- Empty list searches are treated as not found and throw `EntityNotFoundException`, producing 404 rather than `200 []`.
- Error bodies use `ErrorResponse` with `timestamp`, `method`, `title`, `status`, `path`, and `error`. The `error` value varies: a map for validation and entity-not-found errors, and a string for several other failures.
- PUT is implemented; PATCH is not. Pagination is not implemented. Do not claim or add either as an existing convention.

## End-to-End Workflows

Follow the closest matching reference procedure and adapt names/routes to the requested feature:

- [POST create workflow](./references/post-workflow.md)
- [GET retrieve workflow](./references/get-workflow.md)
- [PUT update workflow](./references/update-workflow.md)
- [DELETE workflow](./references/delete-workflow.md)

## Validation and Errors

- [DTO validation rules and response behavior](./references/validation-guidelines.md)
- [Exception handling and error response conventions](./references/exception-handling.md)

Apply `@Valid` to request DTOs in controller method parameters, as the POST and PUT methods do. Keep field constraints and user-facing messages on the DTO. The global advice, not the controller, formats validation errors.

Use `EntityNotFoundException.builder().errorMessage(...).build()` for the reference's missing-resource cases. Its default code is `ERR2002-420`; `GlobalExceptionHandler` maps it to 404. Add explicit advice when adding a new custom exception so its HTTP status and `ErrorResponse` shape are intentional. The reference does not handle database constraint exceptions or provide a general 500 response formatter.

## Persistence, Mapping, and Operations

- Keep request fields in DTOs; entities carry persistence annotations and relationships. `AuthorDTO` and `BookDTO` exclude their relationship object.
- Use `AuthorMapper.convertToAuthor` / `BookMapper.convertToBook` to map request DTOs to entities. Both mapper classes also expose the reverse conversion, although it is not used by current controllers.
- Keep repository calls behind services. Use derived repository methods for ordinary filters, `Sort` for dynamic ordering, and only use an explicit native `@Query` when that matches the required query (the author email-pattern search is the reference example).
- The book/author association is one-to-one. `Book.author` owns the join column; `Author.book` is inverse (`mappedBy = "author"`). Keep both Java references synchronized when creating or reassigning the relationship, and inspect delete behavior before changing it.
- No service method is annotated `@Transactional`. Do not claim a service transaction boundary exists. For multi-step persistence changes, inspect the target's transaction behavior and tests; do not assume repository calls make the entire service operation atomic.
- There is no Spring Security configuration, pagination convention, or PATCH route in the reference. `application.properties` configures an in-memory H2 database, H2 console, SQL output, and `ddl-auto=create-drop`; these are project runtime settings, not API patterns to copy into production without checking the target environment.

## Logging and Tests

`GlobalExceptionHandler` uses SLF4J and logs handled failures at ERROR. Controllers and services do not show a consistent per-operation logging pattern. `logback.xml` configures console output and project-package rolling files. Avoid adding noisy logs by default and follow the target's existing policy.

The only checked-in test is a Spring context-load smoke test; there are no endpoint, service, validation, or repository tests in this reference. Add focused tests for new behavior using the target project's test conventions rather than treating the smoke test as adequate API coverage.

## Implementation Checklist

1. Inspect neighboring code and the target's package/dependency/test conventions; resolve differences before choosing a pattern.
2. Define request DTO fields and constraints. Do not add a relationship object to the DTO by default; the reference passes related IDs as query parameters for books.
3. Add a service interface method and implement business behavior in the matching `*ServiceImpl`.
4. Put data access in a `ListCrudRepository`-style repository method; use existing query conventions and avoid repository access from controllers.
5. Add or reuse a mapper for DTO/entity conversion. For updates, load the existing entity, copy intended fields, and save it instead of replacing its identifier/relationships from untrusted input.
6. Bind the route in the controller, add `@Valid` to DTO bodies, delegate to the service, and match the established response status/body convention.
7. Check empty-result and missing-ID behavior, related-entity changes, and exception advice mapping. Do not silently change empty-list behavior or invent an error envelope.
8. Add focused tests for success, validation, not-found, and relevant relationship/query cases. Run the narrow tests and project build.
9. Report any reference gaps that remain relevant: no PATCH, paging, security, explicit service transactions, database-exception mapping, or endpoint tests.

For code examples and operation-specific ordering, use the linked reference notes rather than inferring a generic Spring Boot workflow.