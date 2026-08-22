package module01.ex04;

import java.util.UUID;

public class Transaction {
    public enum Category {
        DEBITS,
        CREDITS
    }

    private final UUID identifier;
    private User sender;
    private User recipient;
    private Category category;
    private int transferAmount;

    public Transaction(User sender, User recipient, int transferAmount) {
        this(sender, recipient, transferAmount, Category.DEBITS);
    }

    public Transaction(User sender, User recipient, int transferAmount, Category category) {
        if (sender == null) {
            throw new IllegalArgumentException("Sender cannot be null");
        }
        if (recipient == null) {
            throw new IllegalArgumentException("Recipient cannot be null");
        }
        if (transferAmount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        this.identifier = UUID.randomUUID();
        this.sender = sender;
        this.recipient = recipient;
        this.transferAmount = transferAmount;
        this.category = category;
    }

    public UUID getIdentifier() {
        return identifier;
    }

    public User getSender() {
        return sender;
    }

    public User getRecipient() {
        return recipient;
    }

    public Category getCategory() {
        return category;
    }

    public int getTransferAmount() {
        return transferAmount;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + identifier +
                ", from=" + sender.getName() +
                ", to=" + recipient.getName() +
                ", amount=" + transferAmount +
                ", category=" + category +
                '}';
    }
}
