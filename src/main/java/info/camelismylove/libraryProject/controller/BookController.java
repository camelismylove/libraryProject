package info.camelismylove.libraryProject.controller;

import info.camelismylove.libraryProject.enums.BookFilterType;
import info.camelismylove.libraryProject.models.Book;
import info.camelismylove.libraryProject.requests.BookCreateRequest;
import info.camelismylove.libraryProject.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    BookService bookService;

    @PostMapping
    public ResponseEntity<Book> saveBook(@Valid @RequestBody BookCreateRequest bookCreateRequest) {
        Book book = bookService.saveBook(bookCreateRequest);
        return new ResponseEntity<>(book, HttpStatus.CREATED);

    }

    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam("filterType")BookFilterType bookFilterType,
                                  @RequestParam("filterValue") String filterValue){
        return bookService.findBooks(bookFilterType, filterValue);

    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<Book> getBookById(@PathVariable int bookId) {
        return ResponseEntity.ok(bookService.getBookById(bookId));
    }
    //TODO: add GET, PATCH, PUT, DELETE APIs for book
}
