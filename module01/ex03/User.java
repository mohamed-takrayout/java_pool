package ex03;

public class User {
    private final int id;
    private String name;
    private int balance;
    private final TransactionsList transactions;

    public User(String name, int balance) {
        this.id = UserIdsGenerator.getInstance().generateId();
        setName(name);
        setBalance(balance);
        this.transactions = new TransactionsLinkedList();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public TransactionsList getTransactions() {
        return transactions;
    }

    public void setBalance(Integer balance) {
        if (balance == null || balance < 0) {
            System.err.println("Illegal Balance: Balance must be a non-null, non-negative value");
            System.exit(-1);
        }
        this.balance = balance;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.err.println("Illegal Name: Name cannot be null or empty");
            System.exit(-1);
        }
        this.name = name;
    }

    public String toString() {
        return "Name: " + getName() + " ID : " + getId() + " Balance : " + getBalance();
    }
}
