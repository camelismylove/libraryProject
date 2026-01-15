package info.camelismylove.libraryProject.service;

import info.camelismylove.libraryProject.models.Student;
import info.camelismylove.libraryProject.repository.StudentRepositoryInterface;
import info.camelismylove.libraryProject.requests.StudentCreateRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepositoryInterface studentRepositoryInterface;


    public Student saveStudent(@Valid StudentCreateRequest studentCreateRequest) {
        Student student = studentCreateRequest.toStudent();
        return studentRepositoryInterface.save(student);
    }

    public Optional<Student> getStudent(int studentId){
        return studentRepositoryInterface.findById(studentId);
    }
}
