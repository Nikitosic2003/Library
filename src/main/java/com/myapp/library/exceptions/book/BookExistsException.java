package com.myapp.library.exceptions.book;

public class BookExistsException extends RuntimeException {
    public BookExistsException(String isbn) {
        super("Book with ISBN " + isbn + " already exists");
    }
}
