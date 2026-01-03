package com.myapp.library.exceptionshandlers;

import com.myapp.library.exceptions.reader.ReaderExistsException;
import com.myapp.library.exceptions.reader.ReaderNotFoundException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ReaderExceptionsHandler {

    @ExceptionHandler(ReaderNotFoundException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String ReaderNotFoundException(ReaderNotFoundException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(ReaderExistsException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.CONFLICT)
    String ReaderExistsException(ReaderExistsException ex) {
        return ex.getMessage();
    }
}
