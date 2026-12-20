# DELETE Workflow

## Delete one

- `DELETE /api/v1/book/{id}` calls `BookService.deleteBookById`. The implementation first loads the entity with `findBookById` (404 if absent), then calls `BookRepository.delete`. The controller returns an empty body with `202 ACCEPTED`.
- `DELETE /api/v1/author/{id}` calls `AuthorService.deleteAuthorById`. The implementation loads the author, checks for an attached book, clears both sides of the one-to-one relationship and saves the book when present, then deletes the author. A missing author becomes 404. The controller returns empty `202 ACCEPTED`.

## Delete all

- `DELETE /api/v1/book` obtains the books through `findAllBooks` and passes them to `BookRepository.deleteAll`; the empty-list check means an empty collection produces 404 rather than a no-op. Response: empty `202 ACCEPTED`.
- `DELETE /api/v1/author` calls `findAllAuthors`, then iterates and delegates each ID to `deleteAuthorById`; an empty collection produces 404. Response: empty `202 ACCEPTED`.

Keep controller methods thin. Inspect cascade and owning-side behavior before reusing deletion logic for another relationship. The reference does not add a transaction annotation around multi-step deletion; do not claim these operations are atomic.