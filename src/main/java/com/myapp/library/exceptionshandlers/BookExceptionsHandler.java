package com.myapp.library.exceptionshandlers;

import com.myapp.library.exceptions.book.BookExistsException;
import com.myapp.library.exceptions.book.BookNotFoundException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class BookExceptionsHandler {

    @ExceptionHandler(BookNotFoundException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String BookNotFoundException(BookNotFoundException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(BookExistsException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.CONFLICT)
    String BookExistsException(BookExistsException ex) {
        return ex.getMessage();
    }
}
