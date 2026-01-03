package com.myapp.library.services;

import com.myapp.library.entities.Book;
import com.myapp.library.entities.BookLoan;
import com.myapp.library.entities.Reader;
import com.myapp.library.exceptions.book.BookNotFoundException;
import com.myapp.library.exceptions.bookloan.BookLoanExistsException;
import com.myapp.library.exceptions.bookloan.BookLoanNotFoundException;
import com.myapp.library.exceptions.reader.ReaderNotFoundException;
import com.myapp.library.repositories.BookLoanRepository;
import com.myapp.library.repositories.BookRepository;
import com.myapp.library.repositories.ReaderRepository;
import com.myapp.library.statuses.BookLoanStatus;
import dto.BookLoanRequest;
import dto.BookLoanResponse;
import dto.ReaderResponse;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class BookLoanService {

    private final BookLoanRepository bookLoanRepository;

    private final BookRepository bookRepository;

    private final ReaderRepository readerRepository;

    @Transactional
    public ResponseEntity<String> issueABook(BookLoanRequest bookLoanRequest){

        Book book = bookRepository.getBookById(bookLoanRequest.getBookId())
                .orElseThrow(() -> new BookNotFoundException(bookLoanRequest.getBookId()));

        Reader reader = readerRepository.getReaderById(bookLoanRequest.getReaderId())
                .orElseThrow(() -> new ReaderNotFoundException(bookLoanRequest.getReaderId()));

        if (bookLoanRepository.getBookLoanByBookIdAndReaderIdAndStatus(book.getId(), reader.getId(), BookLoanStatus.Issued)
                .isPresent()) {
            throw new BookLoanExistsException(bookLoanRequest.getBookId(), bookLoanRequest.getReaderId());
        }

        BookLoan bookLoan = new BookLoan();

        System.out.println("STATUS = " + bookLoan.getStatus());

        bookLoan.setBook(book);
        bookLoan.setReader(reader);
        bookLoan.setDueDate(LocalDate.parse(bookLoanRequest.getDueDate()));
        bookLoan.setStatus(BookLoanStatus.Issued);


        bookLoanRepository.save(bookLoan);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/reader/{id}")
                .buildAndExpand(reader.getId())
                .toUri();

        return ResponseEntity.created(location).body("The book has been issued");
    }

    public ResponseEntity<String> returnABook(long id) {
        BookLoan bookLoan = bookLoanRepository.getBookLoanById(id)
                .orElseThrow(() -> BookLoanNotFoundException.forId(id));

        bookLoan.setReturnDate(LocalDate.now());
        bookLoan.setStatus(BookLoanStatus.Returned);
        bookLoanRepository.save(bookLoan);

        BookLoanResponse bookLoanResponse = new BookLoanResponse();

        bookLoanResponse.setBookId(bookLoan.getBook().getId());
        bookLoanResponse.setBookId(bookLoan.getBook().getId());
        bookLoanResponse.setReaderId(bookLoan.getReader().getId());
        bookLoanResponse.setLoanDate(bookLoan.getLoanDate());
        bookLoanResponse.setDueDate(bookLoan.getDueDate());
        bookLoanResponse.setReturnDate(bookLoan.getReturnDate());
        bookLoanResponse.setStatus(BookLoanStatus.Returned);

        bookLoanRepository.save(bookLoan);

        return ResponseEntity.ok("The book was return successfully");
    }

    public List<BookLoanResponse> getBookLoansByUserId(long readerId) {
        Reader reader = readerRepository.getReaderById(readerId)
                .orElseThrow(() -> new ReaderNotFoundException(readerId));

        List<BookLoan> bookLoans = bookLoanRepository.getBookLoansByReaderId(readerId);

        if (bookLoans.isEmpty()) {
            throw BookLoanNotFoundException.forBookLoans();
        }

        return bookLoans.stream()
                .map(this::convertReaderToReaderResponse)
                .collect(Collectors.toList());
    }

    public List<BookLoanResponse> getOverDueBooks() {

        List<BookLoan> overDueBooks = bookLoanRepository.getBookLoansByDueDateIsBefore(LocalDate.now());

        if (overDueBooks.isEmpty()) {
            throw BookLoanNotFoundException.forOverDueBooks();
        }

        return overDueBooks.stream()
                .map(this::convertReaderToReaderResponse)
                .collect(Collectors.toList());
    }

    public BookLoanResponse convertReaderToReaderResponse(BookLoan bookLoan) {

        BookLoanResponse bookLoanResponse = new BookLoanResponse();
        bookLoanResponse.setId(bookLoan.getId());
        bookLoanResponse.setBookId(bookLoan.getBook().getId());
        bookLoanResponse.setReaderId(bookLoan.getReader().getId());
        bookLoanResponse.setLoanDate(bookLoan.getLoanDate());
        bookLoanResponse.setDueDate(bookLoan.getDueDate());
        bookLoanResponse.setReturnDate(bookLoan.getReturnDate());
        bookLoanResponse.setStatus(bookLoan.getStatus());

        return bookLoanResponse;
    }
}
