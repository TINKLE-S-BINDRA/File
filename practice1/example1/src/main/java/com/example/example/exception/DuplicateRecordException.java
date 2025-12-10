package com.example.example.exception;
public class DuplicateRecordException extends RuntimeException {

    public DuplicateRecordException(String message) {
        super(message);  // Pass the error message to the superclass (RuntimeException)
    }
}