package ex05;

public class IllegalTransactionException extends RuntimeException {
    public IllegalTransactionException(String message) {
        super("IllegalTransactionException: " + message);
    }
}
