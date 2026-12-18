---
description: "Use when writing Java or Spring Boot code, DTOs and entities, dependency injection, Maven configuration, or JUnit 5 tests in this workspace."
name: "Java 17 Spring Boot Guidelines"
applyTo: "src/**/*.java"
---

# Java 17 and Spring Boot Guidelines

- Use Java 17 language features and APIs; do not require a newer JDK.
- Keep Maven as the build tool and ensure the project Java level remains `17`.
- Follow standard Java package, class, method, and field naming conventions.
- Prefer focused classes and small methods with clear responsibilities.
- Use constructor injection for Spring components. Declare dependencies as `final` fields and annotate the component with Lombok's `@RequiredArgsConstructor`; do not use field injection or `@Autowired`.
- Use Lombok for DTOs and JPA entities. Prefer the narrow Lombok annotations needed by each class, such as `@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor`, `@Builder`, and `@RequiredArgsConstructor`.
- Do not introduce generated setters or constructors into DTO or entity code unless Lombok does not meet a framework or serialization requirement.
- Keep persistence entities in the entity package and keep transport data in DTO classes rather than exposing JPA entities from controller APIs.
- Use JUnit 5 (`org.junit.jupiter.api`) for unit tests. Use `@Test`, lifecycle annotations as needed, and AssertJ or JUnit assertions consistently.
- Use Mockito for dependencies in unit tests; use constructor injection and verify behavior where interaction assertions add value.
- Prefer Spring test slices and `MockMvc` for web integration tests when a focused test is sufficient, and use clear test names such as `shouldReturnEmployeeWhenFound`.
- Keep test source code independent of implementation details and cover success, validation, and failure cases.
