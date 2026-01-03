package com.myapp.library.exceptions.bookloan;

public class BookLoanNotFoundException extends RuntimeException {

    private BookLoanNotFoundException(String message) {
        super(message);
    }

    public static BookLoanNotFoundException forId(long id) {
        return new BookLoanNotFoundException("Book loan with id " + id + " does not exist");
    }

    public static BookLoanNotFoundException forBookLoans() {
        return new BookLoanNotFoundException("There are no book loans");
    }

    public static BookLoanNotFoundException forOverDueBooks() {
        return new BookLoanNotFoundException("There are no overdue books");
    }
}
