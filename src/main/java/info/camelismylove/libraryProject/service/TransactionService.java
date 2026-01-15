package info.camelismylove.libraryProject.service;

import info.camelismylove.libraryProject.enums.TransactionType;
import info.camelismylove.libraryProject.exceptions.TransactionServiceException;
import info.camelismylove.libraryProject.models.Book;
import info.camelismylove.libraryProject.models.Student;
import info.camelismylove.libraryProject.models.Transaction;
import info.camelismylove.libraryProject.repository.TransactionRepositoryInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class TransactionService {

    @Autowired
    StudentService studentService;

    @Autowired
    BookService bookService;

    @Autowired
    TransactionRepositoryInterface transactionRepositoryInterface;

    //@Value("${book.return.max.allowedDays}") - add this to application.properties: book.return.max.allowedDays=14 - or alternative as below
    private int maxAllowedDays = 14;

    public String transact(String transactionType, int studentId, int bookId) {

    //2 types of transaction: 1) issue 2) return

    //issue
//        1) Student is valid
//        2) Book is valid
//        3) book is available
//        4) make the transaction
//        5) make the book unavailable

    //return
//        1) Student is valid
//        2) Book is valid
//        3) book is issued to this particular student
//        4) make the transaction
//        5) make the book available


    //check if student is valid
    Optional<Student> student = studentService.getStudent(studentId);

        if(student.isEmpty())

    {
        throw new TransactionServiceException("Student is not valid");
    }

        Optional<Book> book = bookService.findBookById(bookId);
        if(book.isEmpty()){
            throw new TransactionServiceException("Book id is invalid");
        }

        if(TransactionType.valueOf(transactionType).equals(TransactionType.ISSUE)){

            //check if book is available
            if(book.get().getStudent() != null){
                throw new TransactionServiceException("The book is not available for issue");
            }

            Transaction transaction = Transaction.builder()
                    .externalId(UUID.randomUUID().toString())
                    .transactionType(TransactionType.ISSUE)
                    .payment(book.get().getCost())
                    .book(book.get()).student(student.get())
                    .build();

            transactionRepositoryInterface.save(transaction);

            //Set the student in book (assign the book to the student)
            book.get().setStudent(student.get());
            bookService.save(book.get());

            return transaction.getExternalId();

        } else if (TransactionType.valueOf(transactionType).equals(TransactionType.RETURN)) {

            //check if the book is issued
            if(book.get().getStudent() == null) {
                throw new TransactionServiceException("Book is not issued to any student");
            }

            //check if the book is issued to the same student
            if(book.get().getStudent().getId() != studentId) {
                throw new TransactionServiceException("Book is not issued to this student");
            }

            Transaction issueTransaction = transactionRepositoryInterface.findTopByBookAndStudentAndTransactionTypeOrderByIdDesc(book.get(), student.get(),
                    TransactionType.ISSUE);

            Transaction transaction = Transaction.builder()
                    .externalId(UUID.randomUUID().toString())
                    .transactionType(TransactionType.RETURN)
                    .payment(book.get().getCost()- calculateFine(issueTransaction))
                    .book(book.get()).student(student.get()).build();
            transactionRepositoryInterface.save(transaction);

            //Make the book available

            book.get().setStudent(null);
            bookService.save(book.get());

            return transaction.getExternalId();
        }
        return null;
    }

    private double calculateFine(Transaction issueTransaction) {
        long issueTime = issueTransaction.getCreatedOn().getTime();
        long returnTime = System.currentTimeMillis();

        long diffInMillis = returnTime - issueTime;
        long daysPassed = TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS);
        if(daysPassed > maxAllowedDays) {
            return ((daysPassed - maxAllowedDays)*1); //multiply the passed days with 1 usd/eur per day
        }
        return 0.0;
    }
}
