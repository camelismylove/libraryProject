package info.camelismylove.libraryProject.repository;

import info.camelismylove.libraryProject.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepositoryInterface extends JpaRepository<Book, Integer> {

    List<Book> findByName(String name);
    List<Book> findByAuthorName(String name);
    List<Book> findByGenre(String genre);
    List<Book> findByCost(int cost);
}
