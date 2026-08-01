package info.camelismylove.libraryProject.repository;

import info.camelismylove.libraryProject.models.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface MyUserRepositoryInterface extends JpaRepository<MyUser, Integer> {

    Optional<MyUser> findByUsername(String username);
}
