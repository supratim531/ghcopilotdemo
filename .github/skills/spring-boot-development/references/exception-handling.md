# Exception Handling

`GlobalExceptionHandler` is annotated `@ControllerAdvice` and extends `ResponseEntityExceptionHandler`. It centralizes error conversion and uses `ErrorResponse` with fields `timestamp`, `method`, `title`, `status`, `path`, and `error`. The `error` field is `Object`, so payload shape depends on the exception.

## Existing mappings

| Exception | HTTP status/title | `error` payload |
| --- | --- | --- |
| `EntityNotFoundException` | 404 / `Not Found` | Map with `code` and `message` |
| `IllegalArgumentException` | 400 / `Bad Request` | Exception message string |
| `PropertyReferenceException` | 400 / `Bad Request` | Exception message string |
| `HttpMessageNotReadableException` | 400 / `Bad Request` | Exception message string |
| `MethodArgumentNotValidException` | 400 / `Bad Request` | Field-to-message map |

`EntityNotFoundException` extends `RuntimeException`, uses Lombok builder/accessors, and defaults `errorCode` to `ERR2002-420`. Services build it with `EntityNotFoundException.builder().errorMessage("...").build()`. It is used for absent IDs and empty result sets. There is no broader custom exception hierarchy.

The advice logs handled failures at ERROR using SLF4J. It does not define explicit handlers for database constraint exceptions or a general unexpected-exception response. Do not promise their status or body based on this code; they fall outside the explicit mappings.

## Adding a not-found condition

Use the established exception in the service, with a useful resource/identifier message:

```java
return this.authorRepository.findById(authorId).orElseThrow(
        () -> EntityNotFoundException.builder()
                .errorMessage("No author found with id " + authorId)
                .build());
```

## Adding another custom exception

First determine the intended status and response shape. Add a focused runtime exception in `exceptions`, then add a specific `@ExceptionHandler` in `GlobalExceptionHandler` that builds `ErrorResponse`, logs consistently, and returns the chosen status. Follow the existing `ErrorResponse.getErrorResponse(status, title, request, error)` helper. Do not add a new handler if an existing exception mapping already gives the intended result. Add tests for status, headers/body fields, and payload shape.

The helper takes `HttpServletRequest`; overridden Spring MVC handlers obtain it by casting `WebRequest` to `ServletWebRequest`. Keep this conversion consistent with existing overrides and avoid copying it into controller methods.