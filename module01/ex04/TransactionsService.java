package module01.ex04;

import java.util.UUID;

public class TransactionsService {
    private final UsersList usersList = new UsersArrayList();

    public User addUser(String name, int balance){
        usersList.addUser(name, balance);
        return usersList.getUserByIndex(usersList.getUsersNumber() - 1);
    }

    public int getUserBalance(User user)
    {
            return user.getBalance();
    }
    public void performTransferTransaction(int senderId, int receiverId,  int transferAmount)
    {
        User sender = usersList.getUserById(senderId);
        User receiver = usersList.getUserById(receiverId);
        sender.makeTransaction(receiver, transferAmount);
    }
    public Transaction[] getTransactions(User user)
    {
        return user.getTransactionList().toArray();
    }
    public void removeTransaction(int userId, UUID transactionUuid){
        User user;
        user = usersList.getUserById(userId);
        TransactionsLinkedList trList = user.getTransactionList();
        trList.removeTransaction(transactionUuid);
    }

    public Transaction[] unpairedTransactions(int userId){
        User user = usersList.getUserById(userId);
        Transaction  listTrs = user.getTransactionList().getBegin();
        TransactionsList unpairedLists = new TransactionsLinkedList();
        while (listTrs != null){
            if (listTrs.getRecipient().getTransactionList().find(listTrs.getIdentifier()) == null){
                unpairedLists.addTransaction(listTrs);
            }
            listTrs = listTrs.next;
        }
        return unpairedLists.toArray();
    }
}
