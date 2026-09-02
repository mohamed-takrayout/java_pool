package ex03;

import java.util.UUID;

public class Program {
    public static void main(String[] args) {
        User a = new User("A", 1000);
        User b = new User("B", 500);
        System.out.println("------------------------------------------------------");
        System.out.println(a);
        System.out.println(b);
        System.out.println("------------------------------------------------------");

        Transaction tx1 = new Transaction(a, b, -100, Transaction.Category.DEBITS);
        Transaction tx2 = new Transaction(a, b, 50, Transaction.Category.CREDITS);

        a.getTransactions().addTransaction(tx1);
        b.getTransactions().addTransaction(tx1);

        a.getTransactions().addTransaction(tx2);
        b.getTransactions().addTransaction(tx2);
        System.out.println("------------------------------------------------------");

        System.out.println("A's transactions count: " + a.getTransactions().toArray().length);
        System.out.println("B's transactions count: " + b.getTransactions().toArray().length);
        System.out.println("------------------------------------------------------");

        System.out.println("A's transactions:");
        for (Transaction tx : a.getTransactions().toArray()) {
            System.out.println(tx);
        }
        System.out.println("------------------------------------------------------");
        System.out.println("B's transactions:");
        for (Transaction tx : b.getTransactions().toArray()) {
            System.out.println(tx);
        }
        System.out.println("------------------------------------------------------");
        UUID idToRemove = tx1.getIdentifier();
        System.out.println("Remove A's first transaction that has ID: " + idToRemove);
        a.getTransactions().removeTransactionById(idToRemove);
        System.out.println("------------------------------------------------------");
        try {
            System.out.println("Again, Remove A's first transaction that has ID: " + idToRemove);
            a.getTransactions().removeTransactionById(idToRemove);
        } catch (TransactionNotFoundException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("------------------------------------------------------");
        System.out.println("A's transactions after removal: " + a.getTransactions().toArray().length);
        for (Transaction tx : a.getTransactions().toArray()) {
            System.out.println(tx);
        }
        System.out.println("------------------------------------------------------");
        System.out.println("B's transactions after A's removal: " + b.getTransactions().toArray().length);
        for (Transaction tx : b.getTransactions().toArray()) {
            System.out.println(tx);
        }
        System.out.println("------------------------------------------------------");
        System.out.println(a);
        System.out.println(b);
    }
}
