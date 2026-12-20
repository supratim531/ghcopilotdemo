# PUT Update Workflow

The reference implements full `PUT` methods and no `PATCH` method. Both update controllers bind the path ID and a validated DTO; book update also accepts optional `authorId` as a query parameter. Both return the updated entity with `201 CREATED` (an observed project convention, even though many APIs choose another status).

## Author

1. `PUT /api/v1/author/{id}` receives `AuthorDTO` via `@Valid @RequestBody`.
2. `AuthorServiceImpl.updateAuthorById` calls `findAuthorById` first, preserving the existing entity and raising 404 if absent.
3. It maps the DTO to an `Author`, copies `firstName`, `lastName`, `email`, and `phone` onto the loaded entity, and saves through `AuthorRepository`.
4. The controller returns the saved entity with `201 CREATED`.

## Book

1. `PUT /api/v1/book/{id}` receives optional `authorId` and validated `BookDTO`.
2. `BookServiceImpl.updateBookById` loads the existing book first, maps the body, and copies title, price, review, and released year onto the loaded entity.
3. If `authorId` is absent, the existing relationship is retained. If present, the service resolves the author (404 if absent); if it differs from the attached author, it links the new author and clears the previous author's inverse `book` field.
4. It saves the existing book and the controller returns it with `201 CREATED`.

For another entity, follow the explicit field-copy style and only alter relationships when requested by the established contract. Do not replace the loaded entity wholesale or allow request input to choose generated IDs. There are no partial-update/null-clearing semantics documented in this reference; define them before introducing PATCH.