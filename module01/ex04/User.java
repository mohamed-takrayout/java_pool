package ex04;

public class User {
    private final int id;
    private String name;
    private Integer balance;
    private final TransactionsList transactions;

    public User(String name, Integer balance) {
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

    public Integer getBalance() {
        return balance;
    }

    public TransactionsList getTransactions() {
        return transactions;
    }

    public final void setBalance(Integer balance) {
        if (balance == null || balance < 0) {
            System.err.println("Illegal Argument: Balance cannot be negative");
            return;
        }
        this.balance = balance;
    }

    public final void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.err.println("Illegal Argument: Name cannot be null or empty");
            return;
        }
        this.name = name;
    }

    public String toString() {
        return "Name: " + getName() + " ID : " + getId() + " Balance : " + getBalance();
    }
}
