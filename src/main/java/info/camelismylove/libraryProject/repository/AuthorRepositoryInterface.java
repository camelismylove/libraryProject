package info.camelismylove.libraryProject.repository;

import info.camelismylove.libraryProject.models.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepositoryInterface extends JpaRepository<Author, Integer> {

    //1st way: no need to write query, just create JPA functions/methods
    Author findByEmail(String email);

    //find the author older than 30, lives in UK, and name starts with R
    //query: select * from author where age>=30 and country='UK' and name like 'r%'
    List<Author> findByAgeGreaterThanEqualAndCountryAndNameStartingWith(
            int age, String country, String prefix);

    //2nd way: JPQL queries such as - field name as in code, not column name!!!
    @Query(value="select a from Author a where a.email=?1")
    public Author getAuthorByEmail(String email);

    //3rd way: Native Query - make nativeQuery=true, and in query enter column name!!!
    //@Query(value="select a from author a where a.email=?1", nativeQuery = true)
    @NativeQuery(value="select a from author a where a.email=?1")
    public Author getAuthorByEmailUsingNative(String email);
}