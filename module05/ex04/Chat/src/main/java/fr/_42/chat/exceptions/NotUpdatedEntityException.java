package fr._42.chat.exceptions;

public class NotUpdatedEntityException extends RuntimeException {

    public NotUpdatedEntityException(String message) {
        super(message);
    }

    public NotUpdatedEntityException(String message, Throwable cause) {
        super(message, cause);
    }
}
