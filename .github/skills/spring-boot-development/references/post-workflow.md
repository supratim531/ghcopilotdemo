# POST Create Workflow

## Author example

Representative path: `AuthorController.saveAuthor` -> `AuthorService.saveAuthor` -> `AuthorServiceImpl.saveAuthor` -> `AuthorMapper.convertToAuthor` -> `AuthorRepository.save`.

1. `POST /api/v1/author` binds a JSON `AuthorDTO` with `@Valid @RequestBody`.
2. Jakarta validation runs before the controller method. Invalid input is handled centrally as 400; see [validation guidelines](./validation-guidelines.md).
3. The controller calls `authorService.saveAuthor(authorDTO)`.
4. The service implementation converts the DTO using `AuthorMapper.convertToAuthor`.
5. It calls `authorRepository.save(author)` and returns the saved `Author`.
6. The controller returns that entity with `201 CREATED`.

The author create path does not check for duplicates itself. Email and phone columns are unique in the entity mapping, but database constraint failures have no explicit handler in the reference.

```java
@PostMapping("")
public ResponseEntity<Author> saveAuthor(@Valid @RequestBody AuthorDTO authorDTO) {
    Author savedAuthor = this.authorService.saveAuthor(authorDTO);
    return new ResponseEntity<>(savedAuthor, HttpStatus.CREATED);
}
```

## Book example with related entity

Representative path: `BookController.saveBook` -> `BookService.saveBook` -> `BookServiceImpl.saveBook` -> `BookMapper.convertToBook` -> `AuthorService.findAuthorById` -> `BookRepository.save`.

1. `POST /api/v1/book?authorId={id}` binds `authorId` as a required query parameter and a validated JSON `BookDTO`.
2. The service maps the DTO, resolves the author through `AuthorService.findAuthorById`, and therefore raises the established 404 if the author is absent.
3. It sets `book.author` and `author.book` to keep both sides of the one-to-one association aligned.
4. It saves through `BookRepository` and returns the saved entity. The controller sends it with `201 CREATED`.

Do not move this lookup/relationship logic into the controller. Check the target's ownership/cascade mapping before copying relationship handling for another domain.