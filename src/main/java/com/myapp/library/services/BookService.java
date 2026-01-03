package com.myapp.library.services;

import com.myapp.library.entities.Book;
import com.myapp.library.entities.Reader;
import com.myapp.library.exceptions.book.BookExistsException;
import com.myapp.library.exceptions.book.BookNotFoundException;
import com.myapp.library.repositories.BookRepository;
import dto.BookRequest;
import dto.BookResponse;
import dto.ReaderResponse;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {
    BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookResponse> getBooks() {
        List<Book> books = bookRepository.findAll();

        if  (books.isEmpty()) {
            throw new BookNotFoundException();
        }

        return books.stream()
                .map(this::convertBookToBookResponse)
                .collect(Collectors.toList());
    }

    public BookResponse getBook(long id) {
        Book book = bookRepository.getBookById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        return convertBookToBookResponse(book);
    }

    public BookResponse getBookByTitleAndAuthor(String title, String author) {
        Book book = bookRepository.getBookByTitleAndAuthor(title, author)
                .orElseThrow(() -> new BookNotFoundException(title, author));

        return convertBookToBookResponse(book);
    }

    public ResponseEntity<BookResponse> addBook(BookRequest bookRequest) {
        if (bookRepository.getBookByIsbn(bookRequest.getIsbn()).isPresent()) {
            throw new BookExistsException(bookRequest.getIsbn());
        }

        Book book = new Book();
        book.setTitle(bookRequest.getTitle());
        book.setAuthor(bookRequest.getAuthor());
        book.setIsbn(bookRequest.getIsbn());
        book.setPublicationYear(bookRequest.getPublicationYear());
        book.setTotalCopies(bookRequest.getTotalCopies());
        book.setAvailableCopies(bookRequest.getAvailableCopies());

        bookRepository.save(book);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(book.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    public ResponseEntity<BookResponse> updateBook(long id, BookRequest bookRequest) {
        Book updatedBook = bookRepository.getBookById(id).orElseThrow(() -> new BookNotFoundException(id));

        updatedBook.setAuthor(bookRequest.getAuthor());
        updatedBook.setTitle(bookRequest.getTitle());
        updatedBook.setIsbn(bookRequest.getIsbn());
        updatedBook.setPublicationYear(bookRequest.getPublicationYear());
        updatedBook.setAvailableCopies(bookRequest.getAvailableCopies());
        updatedBook.setTotalCopies(bookRequest.getTotalCopies());
        bookRepository.save(updatedBook);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(updatedBook.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }


    @Transactional
    public void deleteBook(long id) {
        bookRepository.removeBookById(id);
    }

    public BookResponse convertBookToBookResponse(Book book) {
        BookResponse bookResponse = new BookResponse();
        bookResponse.setId(book.getId());
        bookResponse.setTitle(book.getTitle());
        bookResponse.setAuthor(book.getAuthor());
        bookResponse.setIsbn(book.getIsbn());
        bookResponse.setPublicationYear(book.getPublicationYear());
        bookResponse.setTotalCopies(book.getTotalCopies());
        bookResponse.setAvailableCopies(book.getAvailableCopies());
        return bookResponse;
    }
}
