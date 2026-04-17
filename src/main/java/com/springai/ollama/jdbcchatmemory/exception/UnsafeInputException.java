package com.springai.ollama.jdbcchatmemory.exception;

public class UnsafeInputException extends RuntimeException {
    public UnsafeInputException(String message) {
        super(message);
    }
}
