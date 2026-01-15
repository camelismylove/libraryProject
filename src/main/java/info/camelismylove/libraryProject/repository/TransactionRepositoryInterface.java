package info.camelismylove.libraryProject.repository;

import info.camelismylove.libraryProject.enums.TransactionType;
import info.camelismylove.libraryProject.models.Book;
import info.camelismylove.libraryProject.models.Student;
import info.camelismylove.libraryProject.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepositoryInterface extends JpaRepository<Transaction, Integer> {
    Transaction findTopByBookAndStudentAndTransactionTypeOrderByIdDesc(Book book, Student student, TransactionType transactionType);

}
