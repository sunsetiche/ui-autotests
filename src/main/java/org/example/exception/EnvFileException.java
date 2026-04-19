package org.example.exception;

public class EnvFileException extends RuntimeException {
    public EnvFileException(String message) { super(message); }
    public EnvFileException(String message, Throwable cause) { super(message, cause); }
}
