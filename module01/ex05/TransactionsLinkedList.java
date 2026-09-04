package ex05;

import java.util.UUID;

public class TransactionsLinkedList implements TransactionsList {
    private Node head;
    private int size;

    private static class Node {
        Transaction transaction;
        Node next;

        Node(Transaction transaction) {
            this.transaction = transaction;
            this.next = null;
        }
    }

    public TransactionsLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void addTransaction(Transaction transaction) {
        if (transaction == null) {
            System.err.println("Illegal Argument: Transaction cannot be null");
            return;
        }
        Node newNode = new Node(transaction);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public Transaction removeTransactionById(UUID id) throws TransactionNotFoundException {
        Transaction removedTransaction;
        if (id == null || head == null) {
            throw new TransactionNotFoundException("Transaction with ID " + id + " not found");
        }
        if (head.transaction.getIdentifier().equals(id)) {
            removedTransaction = head.transaction;
            head = head.next;
            size--;
            return removedTransaction;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.transaction.getIdentifier().equals(id)) {
                removedTransaction = current.next.transaction;
                current.next = current.next.next;
                size--;
                return removedTransaction;
            }
            current = current.next;
        }
        throw new TransactionNotFoundException("Transaction with ID " + id + " not found");
    }

    public Transaction[] toArray() {
        Transaction[] array = new Transaction[size];
        Node current = head;
        int index = 0;
        while (current != null) {
            array[index++] = current.transaction;
            current = current.next;
        }
        return array;
    }
}
