package com.myapp.library.exceptionshandlers;

import com.myapp.library.exceptions.bookloan.BookLoanExistsException;
import com.myapp.library.exceptions.bookloan.BookLoanNotFoundException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class BookLoanExceptionsHandler {

    @ExceptionHandler
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String BookLoanNotFoundException(BookLoanNotFoundException e) {
        return e.getMessage();
    }

    @ExceptionHandler
    @ResponseBody
    @ResponseStatus(HttpStatus.CONFLICT)
    String BookLoanExistsException(BookLoanExistsException e) {
        return e.getMessage();
    }
}
