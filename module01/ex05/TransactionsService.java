package ex05;

import java.util.UUID;

public class TransactionsService {
    private final UsersList usersList;

    public TransactionsService() {
        this.usersList = new UsersArrayList();
    }

    public User addUser(String name, Integer balance) {
        if (name == null || name.trim().isEmpty()) {
            System.err.println("Illegal argument: Name cannot be null or empty");
            return null;
        }
        if (balance == null || balance < 0) {
            System.err.println("Illegal argument: Balance cannot be null or negative");
            return null;
        }
        User userToAdd = new User(name, balance);
        usersList.add(userToAdd);
        return userToAdd;
    }

    public User getUserById(int userId) throws UserNotFoundException {
        return usersList.getById(userId);
    }

    public Integer getUserBalance(int userId) throws UserNotFoundException {
        User user = usersList.getById(userId);
        return user.getBalance();
    }

    public void performTransfer(int senderId, int recipientId, Integer amount)
            throws IllegalTransactionException, UserNotFoundException {
        if (amount == null || amount <= 0) {
            throw new IllegalTransactionException("Transfer amount must be positive");
        }
        User sender = usersList.getById(senderId);
        User recipient = usersList.getById(recipientId);
        if (sender.getBalance() - amount < 0) {
            throw new IllegalTransactionException("Insufficient balance for transfer try " + sender.getBalance());
        }
        Transaction debit = new Transaction(sender, recipient, amount * -1, Transaction.Category.DEBITS);
        Transaction credit = new Transaction(debit);
        credit.setCategory(Transaction.Category.CREDITS);
        credit.setTransferAmount(amount);
        sender.getTransactions().addTransaction(debit);
        recipient.getTransactions().addTransaction(credit);
    }

    public Transaction[] getTransactionsByUser(int userId) throws UserNotFoundException {
        User user = usersList.getById(userId);
        return user.getTransactions().toArray();
    }

    public Transaction removeTransactionById(int userId, UUID transactionId)
            throws UserNotFoundException, TransactionNotFoundException {
        User user = usersList.getById(userId);
        return user.getTransactions().removeTransactionById(transactionId);
    }

    public Transaction[] getUnpairedTransactions() {
        TransactionsList unpairedList = new TransactionsLinkedList();
        TransactionsList allTransactions = new TransactionsLinkedList();

        for (int i = 0; i < usersList.getSize(); i++) {
            User user = usersList.getByIndex(i);
            for (Transaction tx : getTransactionsByUser(user.getId())) {
                allTransactions.addTransaction(tx);
            }
        }
        Transaction[] allTransactionsArray = allTransactions.toArray();
        for (Transaction tr0 : allTransactionsArray) {
            int count = 0;
            for (Transaction tr : allTransactionsArray) {
                if (tr0.getIdentifier().equals(tr.getIdentifier())) {
                    count++;
                }
            }
            if (count < 2) {
                unpairedList.addTransaction(tr0);
            }
        }

        return unpairedList.toArray();
    }
}
