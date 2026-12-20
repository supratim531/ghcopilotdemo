# Validation Guidelines

The project includes `spring-boot-starter-validation` and uses Jakarta constraints on request DTO fields. Validation is triggered by `@Valid` on `@RequestBody` parameters in POST and PUT controller methods. It is not shown for query parameters, path variables, or entity fields.

## Observed constraints

- `AuthorDTO.firstName` / `lastName`: `@Size(min = 2, max = 100)` and `@NotBlank`, each with explicit messages.
- `AuthorDTO.email`: `@Email` and `@NotBlank`.
- `AuthorDTO.phone`: `@Pattern(regexp = "^\\d{10}$")` and `@NotBlank`.
- `BookDTO.title`: `@Size(max = 255)` and `@NotBlank`.
- `BookDTO.price`: `@NotNull` and `@Min(5)`.
- `BookDTO.review`: `@Min(0)` and `@Max(10)`; notably there is no `@NotNull`, so null is accepted by these constraints.
- `BookDTO.releasedYear`: `@NotBlank` and `@Pattern(regexp = "^[1-9]\\d{3}$")`.

No custom validation annotations or class-level validators are implemented. The DTOs use Lombok `@Data`, `@Builder`, `@NoArgsConstructor`, and `@AllArgsConstructor`.

## Error behavior

`GlobalExceptionHandler` overrides `handleMethodArgumentNotValid`. It gathers all binding errors into a `LinkedHashMap<String, String>` keyed by field name, with the constraint's default message as the value, then puts that map in `ErrorResponse.error`. The response has title `Bad Request`, status 400, request method/path, and a `LocalDateTime` timestamp. If a field has multiple violations, the map key is overwritten by the later error; it is not a list of messages.

Malformed JSON / unreadable body is handled separately by `handleHttpMessageNotReadable` as 400 with a string error message. Do not claim every invalid request becomes the same map structure.

```java
public ResponseEntity<Author> saveAuthor(@Valid @RequestBody AuthorDTO authorDTO) {
    Author savedAuthor = this.authorService.saveAuthor(authorDTO);
    return new ResponseEntity<>(savedAuthor, HttpStatus.CREATED);
}
```

When adding a field, put its constraints and clear messages on its request DTO, ensure the controller parameter uses `@Valid`, and verify the actual failure response. Add method-parameter constraints only if explicitly required and wire their exception mapping; it is not an existing pattern here.