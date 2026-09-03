package ex01;

public class User {
    private final int id;
    private String name;
    private Integer balance;

    public User(String name, Integer balance) {
        this.id = UserIdsGenerator.getInstance().generateId();
        setBalance(balance);
        setName(name);
    }

    public void setBalance(Integer balance) {
        if (balance == null || balance < 0) {
            System.err.println("Illegal Argument: Balance must be a non-null, non-negative value");
            return;
        }
        this.balance = balance;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.err.println("Illegal Argument: Name cannot be null or empty");
            return;
        }
        this.name = name;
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

    public String toString() {
        return "Name: " + getName() + " ID : " + getId() + " Balance : " + getBalance();
    }
}
