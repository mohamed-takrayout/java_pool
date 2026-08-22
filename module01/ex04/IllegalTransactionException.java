package module01.ex04;

public class IllegalTransactionException extends RuntimeException {
    public IllegalTransactionException(String message) {
        super(message);
    }

    public IllegalTransactionException(String message, Throwable cause) {
        super(message, cause);
    }
}
