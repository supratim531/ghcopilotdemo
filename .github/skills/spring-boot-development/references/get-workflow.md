# GET Retrieve Workflow

## Single records

- `GET /api/v1/author/{id}` calls `AuthorService.findAuthorById`; `AuthorServiceImpl` uses `AuthorRepository.findById(...).orElseThrow(...)`. Missing IDs become `EntityNotFoundException`, handled as 404. The controller returns the entity with `200 OK`.
- `GET /api/v1/book/{id}` follows the corresponding `BookService` -> `BookRepository.findById` path and returns `Book` with `200 OK`; missing IDs also become 404.

## Lists and filters

- `GET /api/v1/author` returns all authors unless `email` or `phone` is supplied. If either is non-null, it calls `findAuthorByEmailOrPhone` and returns one matching author. The repository uses `findByEmailOrPhone`; no filter yields a list, while filtered lookup yields one record.
- `GET /api/v1/author/email?pattern=...` calls `findAllAuthorsByEmailPattern`; its repository method uses a native `LIKE` query. An empty result throws not-found.
- `GET /api/v1/book` returns all books, or uses `findByTitleContaining(title)` when `title` is supplied. Empty results throw not-found.
- `GET /api/v1/book/sort?property=...&direction=ASC` calls `findAllBooksByOrderBy`, which constructs Spring Data `Sort` and calls `findAll(sort)`. The default direction is `ASC`. Invalid property references are converted to 400; invalid direction may surface as `IllegalArgumentException`, also mapped to 400.
- `GET /api/v1/book/price?start=...&end=...` uses `findByPriceBetween`; `/releasedYear?start=...&end=...` uses `findByReleasedYearBetween`. Empty results become 404.

Each successful GET returns entity/entities directly in `ResponseEntity` with `200 OK`; there is no pagination or common response wrapper. Preserve the observed 404-on-empty behavior when matching this project. If the requested API needs a different list contract, make that choice explicit rather than assuming it.