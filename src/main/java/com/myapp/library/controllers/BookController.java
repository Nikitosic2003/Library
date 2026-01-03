package com.myapp.library.controllers;

import com.myapp.library.services.BookService;
import dto.BookRequest;
import dto.BookResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("")
    public List<BookResponse> getBooks() {
        return bookService.getBooks();
    }

    @GetMapping("/{id}")
    public BookResponse getBook(@PathVariable("id") long idd) {
        return bookService.getBook(idd);
    }

    @GetMapping("/search")
    public BookResponse getBookByTitleAndAuthor(@RequestParam("title") String Title, @RequestParam("author") String Author) {
        return bookService.getBookByTitleAndAuthor(Title, Author);
    }


    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<BookResponse> addBook(
            @RequestHeader(name = "X-COM-PERSIST", required = true) String headerPersist,
            @RequestHeader(name = "X-COM-LOCATION", required = false) String headerLocation,
            @Valid @RequestBody BookRequest bookRequest) throws Exception
    {
        return bookService.addBook(bookRequest);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(
            @RequestHeader(name = "X-COM-PERSIST", required = true) String headerPersist,
            @RequestHeader(name = "X-COM-LOCATION", required = false) String headerLocation,
            @Valid @RequestBody BookRequest bookRequest,
            @PathVariable("id") long idd)
    {
        return bookService.updateBook(idd, bookRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable("id") long idd) {
        bookService.deleteBook(idd);
    }
}
