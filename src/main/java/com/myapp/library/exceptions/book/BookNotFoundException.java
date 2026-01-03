package com.myapp.library.exceptions.book;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(long id) {
        super("Book with id " + id + " does not exist");
    }

    public BookNotFoundException(String title, String author) {
        super("Book with title " + title + " and author " + author + " does not exist");
    }

    public BookNotFoundException() {
        super("There are no books in the library");
    }
}
