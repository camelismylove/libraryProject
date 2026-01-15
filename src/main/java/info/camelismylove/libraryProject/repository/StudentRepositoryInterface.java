package info.camelismylove.libraryProject.repository;

import info.camelismylove.libraryProject.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepositoryInterface extends JpaRepository<Student, Integer> {
}
