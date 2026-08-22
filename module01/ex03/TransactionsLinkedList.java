package module01.ex03;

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

    @Override
    public void addTransaction(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }
        Node newNode = new Node(transaction);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    @Override
    public void removeTransactionById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        if (head == null) {
            throw new TransactionNotFoundException("Transaction with ID " + id + " not found");
        }
        if (head.transaction.getIdentifier().equals(id)) {
            head = head.next;
            size--;
            return;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.transaction.getIdentifier().equals(id)) {
                current.next = current.next.next;
                size--;
                return;
            }
            current = current.next;
        }
        throw new TransactionNotFoundException("Transaction with ID " + id + " not found");
    }

    @Override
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
