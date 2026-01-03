package com.myapp.library.repositories;

import com.myapp.library.entities.BookLoan;
import com.myapp.library.statuses.BookLoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BookLoanRepository extends JpaRepository<BookLoan, String> {
    List<BookLoan> getBookLoansByReaderId(Long readerId);

    List<BookLoan> getBookLoansByDueDateIsBefore(LocalDate dueDateBefore);

    Optional<BookLoan> getBookLoanById(long id);

    Optional<BookLoan> getBookLoanByBookIdAndReaderIdAndStatus(long bookId, long readerId, BookLoanStatus bookLoanStatus);
}
