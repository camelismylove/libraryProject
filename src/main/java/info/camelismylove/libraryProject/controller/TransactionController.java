package info.camelismylove.libraryProject.controller;

import info.camelismylove.libraryProject.models.Transaction;
import info.camelismylove.libraryProject.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    @Autowired
    TransactionService transactionService;

    @PostMapping("/{transactionType}")
    public ResponseEntity<String> transact(@RequestParam("studentId") int studentId,
                                                @RequestParam("bookId") int bookId,
                                                @PathVariable("transactionType") String transactionType) {

        return new ResponseEntity<>(transactionService.transact(transactionType, studentId, bookId), HttpStatus.CREATED);

    }


}
