package ex04;

import java.util.UUID;

public class Program {
    public static void main(String[] args) {
        TransactionsService service = new TransactionsService();

        User a = service.addUser("A", 1000);
        User b = service.addUser("B", 500);
        User c = service.addUser("C", 800);

        System.out.println("Initial Balances:");
        System.out.println("A: " + service.getUserBalance(a.getId()));
        System.out.println("B: " + service.getUserBalance(b.getId()));
        System.out.println("C: " + service.getUserBalance(c.getId()));
        System.out.println("--------------------------------------------------");

        System.out.println("Performing transfers...");
        service.performTransfer(a.getId(), b.getId(), 100);
        service.performTransfer(b.getId(), c.getId(), 50);
        service.performTransfer(a.getId(), c.getId(), 75);
        System.out.println("--------------------------------------------------");

        System.out.println("Balances After Transfers:");
        System.out.println("A: " + service.getUserBalance(a.getId()));
        System.out.println("B: " + service.getUserBalance(b.getId()));
        System.out.println("C: " + service.getUserBalance(c.getId()));
        System.out.println("--------------------------------------------------");

        System.out.println("A's Transactions:");
        for (Transaction tx : service.getTransactionsByUser(a.getId())) {
            System.out.println("  " + tx);
        }
        System.out.println("--------------------------------------------------");

        System.out.println("B's Transactions:");
        for (Transaction tx : service.getTransactionsByUser(b.getId())) {
            System.out.println("  " + tx);
        }
        System.out.println("--------------------------------------------------");

        System.out.println("C's Transactions:");
        for (Transaction tx : service.getTransactionsByUser(c.getId())) {
            System.out.println("  " + tx);
        }
        System.out.println("--------------------------------------------------");

        System.out.println("Removing A's first transaction...");
        Transaction[] aTx = service.getTransactionsByUser(a.getId());
        if (aTx.length > 0) {
            UUID txToRemove = aTx[0].getIdentifier();
            service.removeTransactionById(a.getId(), txToRemove);
            System.out.println("Removed transaction: " + txToRemove);
        }
        System.out.println("--------------------------------------------------");

        System.out.println("Unpaired Transactions (appearing in only one user's list):");
        Transaction[] unpairedTx = service.getUnpairedTransactions();
        System.out.println("Count: " + unpairedTx.length);
        for (Transaction tx : unpairedTx) {
            System.out.println("  " + tx);
        }
                System.out.println("--------------------------------------------------");

        System.out.println("A's Transactions:");
        for (Transaction tx : service.getTransactionsByUser(a.getId())) {
            System.out.println("  " + tx);
        }
        System.out.println("--------------------------------------------------");

        System.out.println("B's Transactions:");
        for (Transaction tx : service.getTransactionsByUser(b.getId())) {
            System.out.println("  " + tx);
        }
        System.out.println("--------------------------------------------------");

        System.out.println("C's Transactions:");
        for (Transaction tx : service.getTransactionsByUser(c.getId())) {
            System.out.println("  " + tx);
        }
        System.out.println("--------------------------------------------------");
    }
}
