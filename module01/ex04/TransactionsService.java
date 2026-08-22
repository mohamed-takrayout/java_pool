package module01.ex04;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TransactionsService {
    private final UsersList usersList;

    public TransactionsService() {
        this.usersList = new UsersArrayList();
    }

    public User addUser(String name, int balance) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        usersList.addUser(name, balance);
        return usersList.getUserByIndex(usersList.getUsersNumber() - 1);
    }

    public int getUserBalance(int userId) {
        User user = usersList.getUserById(userId);
        return user.getBalance();
    }

    public void performTransfer(int senderId, int recipientId, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        User sender = usersList.getUserById(senderId);
        User recipient = usersList.getUserById(recipientId);

        if (sender.getBalance() - amount < 0) {
            throw new IllegalTransactionException("Insufficient balance for transfer");
        }

        // Create DEBIT transaction for sender
        Transaction debit = new Transaction(sender, recipient, amount, Transaction.Category.DEBITS);
        // Create CREDIT transaction for recipient
        Transaction credit = new Transaction(sender, recipient, amount, Transaction.Category.CREDITS);

        // Add to sender's list
        sender.getTransactions().addTransaction(debit);
        // Add to recipient's list
        recipient.getTransactions().addTransaction(credit);

        // Update balances
        sender.setBalance(sender.getBalance() - amount);
        recipient.setBalance(recipient.getBalance() + amount);
    }

    public Transaction[] getTransactionsByUser(int userId) {
        User user = usersList.getUserById(userId);
        return user.getTransactions().toArray();
    }

    public void removeTransactionById(int userId, UUID transactionId) {
        User user = usersList.getUserById(userId);
        user.getTransactions().removeTransactionById(transactionId);
    }

    public Transaction[] getUnpairedTransactions() {
        Map<UUID, Integer> transactionCount = new HashMap<>();
        TransactionsList unpairedList = new TransactionsLinkedList();

        // Count occurrences of each transaction UUID across all users
        for (int i = 0; i < usersList.getUsersNumber(); i++) {
            User user = usersList.getUserByIndex(i);
            for (Transaction tx : user.getTransactions().toArray()) {
                UUID id = tx.getIdentifier();
                transactionCount.put(id, transactionCount.getOrDefault(id, 0) + 1);
            }
        }

        // Collect transactions that appear only once
        for (int i = 0; i < usersList.getUsersNumber(); i++) {
            User user = usersList.getUserByIndex(i);
            for (Transaction tx : user.getTransactions().toArray()) {
                if (transactionCount.get(tx.getIdentifier()) == 1) {
                    unpairedList.addTransaction(tx);
                }
            }
        }

        return unpairedList.toArray();
    }
}
