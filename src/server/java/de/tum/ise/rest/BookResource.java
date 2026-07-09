package de.tum.ise.rest;

import de.tum.ise.model.Book;
import de.tum.ise.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/books")
public class BookResource {

    private final BookService bookService;

    public BookResource(BookService bookService) {
        this.bookService = bookService;
    }

    // TODO Part 1.2. & Part 3: Implement ALL the required endpoints here.
    // - POST /books: Create a book.
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        return new ResponseEntity<>(bookService.saveBook(book), HttpStatus.OK);

    }
    // - PUT /books/{bookId}: Update a book.
    @PutMapping("/{bookId}")
    public ResponseEntity<Book> updateBook(@RequestBody Book book, @PathVariable UUID bookId) {
        return new ResponseEntity<>(bookService.saveBook(book), HttpStatus.OK);
    }
    // - DELETE /books/{bookId}: Delete a book.
    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable UUID bookId) {
        bookService.deleteBook(bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    // - GET /books: Get all books, with optional filtering by author and genre.
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(
            @RequestParam(required = false) String author, @RequestParam(required = false) Book.Genre genre) {
        return new ResponseEntity<>(bookService.getAllBooks(author, genre), HttpStatus.OK);
    }
    // - POST /books/{bookId}/checkout: Checks out a book. Return 409 (Conflict) if not possible.
    @PostMapping("/{bookId}/checkout")
    public ResponseEntity<Book> checkoutBook(@PathVariable UUID bookId) {
        if(bookService.checkOutBook(bookId)!=null && bookService.checkOutBook(bookId).isPresent()) {
            return new ResponseEntity<>(bookService.checkOutBook(bookId).get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.CONFLICT);
    }
    // - POST /books/{bookId}/return: Returns a book. Return 409 (Conflict) if not possible.
    @PostMapping("/{bookId}/return")
    public ResponseEntity<Book> returnBook(@PathVariable UUID bookId) {
        if(bookService.returnBook(bookId)!= null && bookService.returnBook(bookId).isPresent()) {
            return new ResponseEntity<>(bookService.returnBook(bookId).get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.CONFLICT);
    }


}