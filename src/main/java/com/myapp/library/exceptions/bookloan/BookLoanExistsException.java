package com.myapp.library.exceptions.bookloan;

public class BookLoanExistsException extends RuntimeException {
    public BookLoanExistsException(long bookId, long readerId) {
        super("The book with id " + bookId + " is already owned by the user with id " + readerId);
    }
}
