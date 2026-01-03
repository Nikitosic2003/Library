package com.myapp.library.controllers;

import com.myapp.library.entities.BookLoan;
import com.myapp.library.services.BookLoanService;
import dto.BookLoanRequest;
import dto.BookLoanResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/loans")
public class BookLoanController {

    private final BookLoanService bookLoanService;

    public BookLoanController(BookLoanService bookLoanService) {
        this.bookLoanService = bookLoanService;
    }

    @PostMapping
    public ResponseEntity<String> issueABook(
            @RequestHeader(name = "X-COM-PERSIST", required = true) String headerPersist,
            @RequestHeader(name = "X-COM-LOCATION", required = false) String headerLocation,
            @Valid @RequestBody BookLoanRequest bookLoanRequest)
    {
        return bookLoanService.issueABook(bookLoanRequest);
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<String> returnABook(
            @RequestHeader(name = "X-COM-PERSIST", required = true) String headerPersist,
            @RequestHeader(name = "X-COM-LOCATION", required = false) String headerLocation,
            @PathVariable("id") long idd)
    {
        return bookLoanService.returnABook(idd);
    }

    @GetMapping("/reader/{readerId}")
    public List<BookLoanResponse> getBookLoansByReaderId(@PathVariable("readerId") long readerIdd) {
        return bookLoanService.getBookLoansByUserId(readerIdd);
    }

    @GetMapping("/overdue")
    public List<BookLoanResponse> getBookLoansByOverdue() {
        return bookLoanService.getOverDueBooks();
    }
}
