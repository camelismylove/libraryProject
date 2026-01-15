package info.camelismylove.libraryProject.service;

import info.camelismylove.libraryProject.models.Author;
import info.camelismylove.libraryProject.repository.AuthorRepositoryInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    @Autowired
    AuthorRepositoryInterface authorRepositoryInterface;


    public Author saveAuthor(Author author) {
        return authorRepositoryInterface.save(author);
    }

    public Author getAuthor(int authorId) {
        return authorRepositoryInterface.findById(authorId).get();
    }
}
