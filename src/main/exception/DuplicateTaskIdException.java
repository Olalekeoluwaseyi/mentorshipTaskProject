package main.exception;

public class DuplicateTaskIdException extends RuntimeException {
    public DuplicateTaskIdException(String message) {
        super(message);
    }
}