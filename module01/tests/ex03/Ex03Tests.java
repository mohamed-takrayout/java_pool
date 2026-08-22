package module01.tests.ex03;

import java.util.UUID;
import module01.ex03.Transaction;
import module01.ex03.TransactionNotFoundException;
import module01.ex03.TransactionsLinkedList;
import module01.ex03.TransactionsList;
import module01.ex03.User;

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
        User alice = new User("Alice", 1000);
        User bob = new User("Bob", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(alice, bob, 100);
        transactions.addTransaction(tx1);

        assertEquals(1, transactions.toArray().length, "Should have 1 transaction after adding");
    }

    private static void testAddMultipleTransactions() {
        User alice = new User("Alice", 1000);
        User bob = new User("Bob", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(alice, bob, 100);
        Transaction tx2 = new Transaction(alice, bob, 50);
        Transaction tx3 = new Transaction(bob, alice, 25);

        transactions.addTransaction(tx1);
        transactions.addTransaction(tx2);
        transactions.addTransaction(tx3);

        assertEquals(3, transactions.toArray().length, "Should have 3 transactions");
    }

    private static void testToArray() {
        User alice = new User("Alice", 1000);
        User bob = new User("Bob", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(alice, bob, 100);
        Transaction tx2 = new Transaction(alice, bob, 50);

        transactions.addTransaction(tx1);
        transactions.addTransaction(tx2);

        Transaction[] array = transactions.toArray();
        assertEquals(tx1.getIdentifier(), array[0].getIdentifier(), "First transaction should match");
        assertEquals(tx2.getIdentifier(), array[1].getIdentifier(), "Second transaction should match");
    }

    private static void testRemoveTransactionById() {
        User alice = new User("Alice", 1000);
        User bob = new User("Bob", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(alice, bob, 100);
        Transaction tx2 = new Transaction(alice, bob, 50);

        transactions.addTransaction(tx1);
        transactions.addTransaction(tx2);

        assertEquals(2, transactions.toArray().length, "Should have 2 transactions initially");

        transactions.removeTransactionById(tx1.getIdentifier());
        assertEquals(1, transactions.toArray().length, "Should have 1 transaction after removal");
        assertEquals(tx2.getIdentifier(), transactions.toArray()[0].getIdentifier(), "Remaining transaction should be tx2");
    }

    private static void testRemoveTransactionNotFound() {
        User alice = new User("Alice", 1000);
        User bob = new User("Bob", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(alice, bob, 100);
        transactions.addTransaction(tx1);

        try {
            transactions.removeTransactionById(UUID.randomUUID());
            throw new AssertionError("Should throw TransactionNotFoundException for non-existent ID");
        } catch (TransactionNotFoundException e) {
            assertTrue(true, "Correctly threw TransactionNotFoundException");
        }
    }

    private static void testRemoveOnlyTransaction() {
        User alice = new User("Alice", 1000);
        User bob = new User("Bob", 500);
        TransactionsList transactions = new TransactionsLinkedList();

        Transaction tx1 = new Transaction(alice, bob, 100);
        transactions.addTransaction(tx1);

        transactions.removeTransactionById(tx1.getIdentifier());
        assertEquals(0, transactions.toArray().length, "Should have 0 transactions after removing the only one");
    }

    private static void testUserHasTransactionsList() {
        User alice = new User("Alice", 1000);
        TransactionsList transactions = alice.getTransactions();

        assertTrue(transactions != null, "User should have a non-null transactions list");

        Transaction tx = new Transaction(alice, new User("Bob", 500), 100);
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
