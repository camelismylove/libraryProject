package info.camelismylove.libraryProject.service;

import info.camelismylove.libraryProject.enums.BookFilterType;
import info.camelismylove.libraryProject.exceptions.BookNotFoundException;
import info.camelismylove.libraryProject.models.Author;
import info.camelismylove.libraryProject.models.Book;
import info.camelismylove.libraryProject.repository.AuthorRepositoryInterface;
import info.camelismylove.libraryProject.repository.BookRepositoryInterface;
import info.camelismylove.libraryProject.requests.BookCreateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    BookRepositoryInterface bookRepositoryInterface;

    @Autowired
    AuthorRepositoryInterface authorRepositoryInterface;

    public Book saveBook(BookCreateRequest bookCreateRequest){
        //convert bookCreateRequest oject to bookDTO
        //Perform business ops on dto object
        //create entity object with details from Dto

        Book book = bookCreateRequest.toBook();
        Author author = book.getAuthor();

        //Logic to check if author already exists
        Author authorFromDb = authorRepositoryInterface.findByEmail(author.getEmail());

        //authorRepositoryInterface.findByAgeGreaterThanEqualAndCountryAndNameStartingWith(30, "UK", "r");

        if(authorFromDb == null) {
            authorFromDb = authorRepositoryInterface.save(author);
        }

        //Adding foreign key of author in the book table
        book.setAuthor(authorFromDb);

        //Validation to check book properties, validate not duplicate
        return bookRepositoryInterface.save(book);
    }

    public List<Book> findBooks(BookFilterType bookFilterType, String filterValue) {

        switch(bookFilterType) {
            case NAME -> {
                return bookRepositoryInterface.findByName(filterValue);
            }
            case ID -> {
                return bookRepositoryInterface.findAllById(new ArrayList<>(Integer.parseInt(filterValue)));
            }
            case AUTHOR_NAME -> {
                return bookRepositoryInterface.findByAuthorName(filterValue);
            }
            case COST -> {
                return bookRepositoryInterface.findByCost(Integer.parseInt(filterValue));
            }
            case GENRE -> {
                return bookRepositoryInterface.findByGenre(filterValue);
            }
        }
        return new ArrayList<>();
    }

    public Optional<Book> findBookById(int bookId) {
        return bookRepositoryInterface.findById(bookId);
    }

    public Book save(Book book){
        return bookRepositoryInterface.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepositoryInterface.findAll();
    }

    public Book getBookById(int bookId) {
        return bookRepositoryInterface.findById(bookId)
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with id: " + bookId
                        ));
    }
}
