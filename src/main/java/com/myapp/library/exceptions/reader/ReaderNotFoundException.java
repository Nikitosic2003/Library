package com.myapp.library.exceptions.reader;

public class ReaderNotFoundException extends RuntimeException {

    public ReaderNotFoundException(long id) {
        super("Reader with id " + id + " does not exist");
    }

    public ReaderNotFoundException() {
        super("There are no readers in the system");
    }
}
