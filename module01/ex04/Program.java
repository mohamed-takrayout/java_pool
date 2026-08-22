package module01.ex04;

import java.util.UUID;

public class Program {
    public static void main(String[] args) {
        TransactionsService service = new TransactionsService();

        User alice = service.addUser("Alice", 1000);
        User bob = service.addUser("Bob", 500);
        User charlie = service.addUser("Charlie", 800);

        System.out.println("Initial Balances:");
        System.out.println("Alice: " + service.getUserBalance(alice.getIdentifier()));
        System.out.println("Bob: " + service.getUserBalance(bob.getIdentifier()));
        System.out.println("Charlie: " + service.getUserBalance(charlie.getIdentifier()));
        System.out.println();

        // Perform some transfers
        System.out.println("Performing transfers...");
        service.performTransfer(alice.getIdentifier(), bob.getIdentifier(), 100);
        service.performTransfer(bob.getIdentifier(), charlie.getIdentifier(), 50);
        service.performTransfer(alice.getIdentifier(), charlie.getIdentifier(), 75);
        System.out.println();

        System.out.println("Balances After Transfers:");
        System.out.println("Alice: " + service.getUserBalance(alice.getIdentifier()));
        System.out.println("Bob: " + service.getUserBalance(bob.getIdentifier()));
        System.out.println("Charlie: " + service.getUserBalance(charlie.getIdentifier()));
        System.out.println();

        System.out.println("Alice's Transactions:");
        for (Transaction tx : service.getTransactionsByUser(alice.getIdentifier())) {
            System.out.println("  " + tx);
        }
        System.out.println();

        System.out.println("Bob's Transactions:");
        for (Transaction tx : service.getTransactionsByUser(bob.getIdentifier())) {
            System.out.println("  " + tx);
        }
        System.out.println();

        System.out.println("Charlie's Transactions:");
        for (Transaction tx : service.getTransactionsByUser(charlie.getIdentifier())) {
            System.out.println("  " + tx);
        }
        System.out.println();

        // Remove a transaction (unpaired)
        System.out.println("Removing Alice's first transaction...");
        Transaction[] aliceTx = service.getTransactionsByUser(alice.getIdentifier());
        if (aliceTx.length > 0) {
            UUID txToRemove = aliceTx[0].getIdentifier();
            service.removeTransactionById(alice.getIdentifier(), txToRemove);
            System.out.println("Removed transaction: " + txToRemove);
        }
        System.out.println();

        System.out.println("Unpaired Transactions (appearing in only one user's list):");
        Transaction[] unpairedTx = service.getUnpairedTransactions();
        System.out.println("Count: " + unpairedTx.length);
        for (Transaction tx : unpairedTx) {
            System.out.println("  " + tx);
        }
    }
}
