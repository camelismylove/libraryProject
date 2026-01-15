package info.camelismylove.libraryProject.controller;

import info.camelismylove.libraryProject.models.Author;
import info.camelismylove.libraryProject.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/author")
public class AuthorController {

    @Autowired
    AuthorService authorService;

    @PostMapping
    public ResponseEntity<Author> saveAuthor(@Valid @RequestBody Author author) {
        Author authorFromDb = authorService.saveAuthor(author);
        return new ResponseEntity<>(authorFromDb, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Author> getAuthor(@RequestParam("authorId") int authorId) {
        return new ResponseEntity<>(authorService.getAuthor(authorId), HttpStatus.OK);
    }
}
