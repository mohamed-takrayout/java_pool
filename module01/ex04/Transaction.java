package ex04;

import java.util.UUID;

public class Transaction {

    public enum Category {
        DEBITS,
        CREDITS,
    }

    private final UUID identifier;
    private User recipient;
    private User sender;
    private Category category;
    private Integer transferAmount;

    public Transaction(User sender, User recipient, Integer transferAmount, Category category) {
        this.identifier = UUID.randomUUID();

        if (sender == null) {
            System.err.println("Illegal Argument: Sender is null");
            System.exit(-1);
        }
        if (recipient == null) {
            System.err.println("Illegal Argument: Recipient is null");
            System.exit(-1);
        }
        if (transferAmount == null) {
            System.err.println("Illegal Argument: Please Enter A non null amount");
            System.exit(-1);
        }
        if (category == null) {
            System.err.println("Illegal Argument: Category is null");
            System.exit(-1);
        }
        if (category == Category.DEBITS && transferAmount >= 0) {
            System.err.println("Illegal Argument: Outgoing transaction amount must be negative");
            System.exit(-1);
        }
        if (category == Category.CREDITS && transferAmount <= 0) {
            System.err.println("Illegal Argument: Incoming transaction amount must be positive");
            System.exit(-1);
        }
        if (category == Category.DEBITS && sender.getBalance() + transferAmount < 0) {
            System.err.println("Illegal Argument: Insufficient funds try " + sender.getBalance() + " USD");
            System.exit(-1);
        }

        setTransferAmount(transferAmount);
        setSender(sender);
        setRecipient(recipient);
        setCategory(category);

        if (category == Category.DEBITS) {
            sender.setBalance(sender.getBalance() + transferAmount);
            recipient.setBalance(recipient.getBalance() - transferAmount);
        } else {
            sender.setBalance(sender.getBalance() + transferAmount);
            recipient.setBalance(recipient.getBalance() - transferAmount);
        }
    }

    public Transaction(Transaction other) {
        this.identifier = other.getIdentifier();
        this.sender = other.getSender();
        this.recipient = other.getRecipient();
        this.transferAmount = other.getTransferAmount();
        this.category = other.getCategory();
    }

    private void setRecipient(User recipient) {
        if (recipient == null) {
            System.err.println("Illegal Argument: Recipient is null");
            System.exit(-1);
        }
        this.recipient = recipient;
    }

    private void setSender(User sender) {
        if (sender == null) {
            System.err.println("Illegal Argument: Sender is null");
            System.exit(-1);
        }
        if (transferAmount == null) {
            System.err.println("Illegal Argument: Please Enter A non null amount");
            System.exit(-1);
        }
        this.sender = sender;
    }

    public final void setCategory(Category category) {
        if (category == null) {
            System.err.println("Illegal Argument: Category is null");
            System.exit(-1);
        }
        this.category = category;
    }

    public final void setTransferAmount(Integer transferAmount) {
        if (transferAmount == null) {
            System.err.println("Illegal Argument: Please Enter A non null amount");
            System.exit(-1);
        }
        this.transferAmount = transferAmount;
    }

    public UUID getIdentifier() {
        return this.identifier;
    }

    public Integer getTransferAmount() {
        return this.transferAmount;
    }

    public User getSender() {
        return sender;
    }

    public User getRecipient() {
        return this.recipient;
    }

    public Category getCategory() {
        return this.category;
    }

    public String toString() {
        return "id=" + identifier +
                ", from=" + sender.getName() +
                ", to=" + recipient.getName() +
                ", amount=" + transferAmount +
                ", category=" + category +
                "";
    }

}
