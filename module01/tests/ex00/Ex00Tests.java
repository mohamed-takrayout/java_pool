package module01.tests.ex00;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import module01.ex00.Transaction;
import module01.ex00.User;

public class Ex00Tests {
    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + " Expected=" + expected + " Actual=" + actual);
        }
    }

    private static void testValidOutgoingTransferUpdatesBalances() {
        User sender = new User(1, "Alice", 1000L);
        User recipient = new User(2, "Bob", 500L);

        Transaction tx = new Transaction(sender, recipient, -250L, Transaction.Category.DEBITS);

        assertEquals(750L, sender.getBalance(), "Sender balance should decrease for an outgoing debit");
        assertEquals(750L, recipient.getBalance(), "Recipient balance should increase for an outgoing debit");
        assertEquals(-250L, tx.getTransferAmount(), "Outgoing amount should be negative");
        assertEquals(sender, tx.getSender(), "Sender should be preserved");
        assertEquals(recipient, tx.getRecipient(), "Recipient should be preserved");
        assertEquals(Transaction.Category.DEBITS, tx.getCategory(), "Category should be preserved");
    }

    private static void testValidIncomingTransferUpdatesBalances() {
        User sender = new User(3, "Alice", 1000L);
        User recipient = new User(4, "Bob", 500L);

        Transaction tx = new Transaction(sender, recipient, 250L, Transaction.Category.CREDITS);

        assertEquals(1250L, sender.getBalance(), "Sender balance should increase for an incoming credit");
        assertEquals(250L, recipient.getBalance(), "Recipient balance should decrease for an incoming credit");
        assertEquals(250L, tx.getTransferAmount(), "Incoming amount should be positive");
        assertEquals(sender, tx.getSender(), "Sender should be preserved");
        assertEquals(recipient, tx.getRecipient(), "Recipient should be preserved");
        assertEquals(Transaction.Category.CREDITS, tx.getCategory(), "Category should be preserved");
    }

    private static void testInvalidTransactionPrintsErrorAndExits() {
        ProcessBuilder processBuilder = new ProcessBuilder(
            "java",
            "-cp",
            System.getProperty("java.class.path"),
            "module01.tests.ex00.InvalidTransactionCase"
        );

        try {
            Process process = processBuilder.start();
            int exitCode = process.waitFor();
            String stderr = new String(process.getErrorStream().readAllBytes(), StandardCharsets.UTF_8);

            assertTrue(exitCode != 0, "Invalid transaction should terminate program with a non-zero exit code");
            assertTrue(stderr.contains("Outgoing transaction amount must be negative") || stderr.contains("Incoming transaction amount must be positive") || stderr.contains("Sender is null"), "Invalid transaction should print an error message to stderr");
        } catch (IOException | InterruptedException e) {
            throw new AssertionError("Failed to run invalid input test: " + e.getMessage(), e);
        }
    }

    public static void main(String[] args) {
        testValidOutgoingTransferUpdatesBalances();
        testValidIncomingTransferUpdatesBalances();
        testInvalidTransactionPrintsErrorAndExits();
        System.out.println("ex00 tests passed");
    }
}
