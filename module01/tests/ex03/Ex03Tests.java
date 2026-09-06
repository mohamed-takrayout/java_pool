package module01.tests.ex03;

import ex03.Transaction;
import ex03.TransactionNotFoundException;
import ex03.TransactionsLinkedList;
import ex03.TransactionsList;
import ex03.User;
import java.util.UUID;

public class Ex03Tests {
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

    private static void testAddTransaction() {
        User a = new User("A", 1000);
        User b = new User("B", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(a, b, 100);
        transactions.addTransaction(tx1);

        assertEquals(1, transactions.toArray().length, "Should have 1 transaction after adding");
    }

    private static void testAddMultipleTransactions() {
        User a = new User("A", 1000);
        User b = new User("B", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(a, b, 100);
        Transaction tx2 = new Transaction(a, b, 50);
        Transaction tx3 = new Transaction(b, a, 25);

        transactions.addTransaction(tx1);
        transactions.addTransaction(tx2);
        transactions.addTransaction(tx3);

        assertEquals(3, transactions.toArray().length, "Should have 3 transactions");
    }

    private static void testToArray() {
        User a = new User("A", 1000);
        User b = new User("B", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(a, b, 100);
        Transaction tx2 = new Transaction(a, b, 50);

        transactions.addTransaction(tx1);
        transactions.addTransaction(tx2);

        Transaction[] array = transactions.toArray();
        assertEquals(tx1.getIdentifier(), array[0].getIdentifier(), "First transaction should match");
        assertEquals(tx2.getIdentifier(), array[1].getIdentifier(), "Second transaction should match");
    }

    private static void testRemoveTransactionById() {
        User a = new User("A", 1000);
        User b = new User("B", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(a, b, 100);
        Transaction tx2 = new Transaction(a, b, 50);

        transactions.addTransaction(tx1);
        transactions.addTransaction(tx2);

        assertEquals(2, transactions.toArray().length, "Should have 2 transactions initially");

        transactions.removeTransactionById(tx1.getIdentifier());
        assertEquals(1, transactions.toArray().length, "Should have 1 transaction after removal");
        assertEquals(tx2.getIdentifier(), transactions.toArray()[0].getIdentifier(), "Remaining transaction should be tx2");
    }

    private static void testRemoveTransactionNotFound() {
        User a = new User("A", 1000);
        User b = new User("B", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(a, b, 100);
        transactions.addTransaction(tx1);

        try {
            transactions.removeTransactionById(UUID.randomUUID());
            throw new AssertionError("Should throw TransactionNotFoundException for non-existent ID");
        } catch (TransactionNotFoundException e) {
            assertTrue(true, "Correctly threw TransactionNotFoundException");
        }
    }

    private static void testRemoveOnlyTransaction() {
        User a = new User("A", 1000);
        User b = new User("B", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(a, b, 100);
        transactions.addTransaction(tx1);

        transactions.removeTransactionById(tx1.getIdentifier());
        assertEquals(0, transactions.toArray().length, "Should have 0 transactions after removing the only one");
    }

    private static void testUserHasTransactionsList() {
        User a = new User("A", 1000);
        TransactionsList transactions = a.getTransactions();

        assertTrue(transactions != null, "User should have a non-null transactions list");

        Transaction tx = new Transaction(a, new User("B", 500), 100);
        transactions.addTransaction(tx);

        assertEquals(1, transactions.toArray().length, "User's transaction list should contain the added transaction");
    }

    public static void main(String[] args) {
        testAddTransaction();
        testAddMultipleTransactions();
        testToArray();
        testRemoveTransactionById();
        testRemoveTransactionNotFound();
        testRemoveOnlyTransaction();
        testUserHasTransactionsList();
        System.out.println("ex03 tests passed");
    }
}
