package module01.ex03;

import java.util.UUID;

public class Program {
    public static void main(String[] args) {
        User alice = new User("Alice", 1000);
        User bob = new User("Bob", 500);

        Transaction tx1 = new Transaction(alice, bob, 100);
        Transaction tx2 = new Transaction(alice, bob, 50);

        alice.getTransactions().addTransaction(tx1);
        bob.getTransactions().addTransaction(tx1);

        alice.getTransactions().addTransaction(tx2);
        bob.getTransactions().addTransaction(tx2);

        System.out.println("Alice's transactions count: " + alice.getTransactions().toArray().length);
        System.out.println("Bob's transactions count: " + bob.getTransactions().toArray().length);
        System.out.println();

        System.out.println("Alice's transactions:");
        for (Transaction tx : alice.getTransactions().toArray()) {
            System.out.println("  ID: " + tx.getIdentifier() + ", Amount: " + tx.getTransferAmount());
        }
        System.out.println();

        System.out.println("Remove Alice's first transaction:");
        UUID idToRemove = tx1.getIdentifier();
        alice.getTransactions().removeTransactionById(idToRemove);

        System.out.println("Alice's transactions after removal: " + alice.getTransactions().toArray().length);
        for (Transaction tx : alice.getTransactions().toArray()) {
            System.out.println("  ID: " + tx.getIdentifier() + ", Amount: " + tx.getTransferAmount());
        }
    }
}
