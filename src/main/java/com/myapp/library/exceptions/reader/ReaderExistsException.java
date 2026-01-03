package com.myapp.library.exceptions.reader;

public class ReaderExistsException extends Exception {
    private ReaderExistsException(String message) {
        super(message);
    }

    public static ReaderExistsException forEmail(String email) {
        return new ReaderExistsException("Reader with email " + email + " already exists");
    }

    public static ReaderExistsException forPhone(String phone) {
        return new ReaderExistsException("Reader with phone " + phone + " already exists");
    }
}
