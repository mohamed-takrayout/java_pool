package ex00;

public class User {
    private final Integer identifier;
    private String name;
    private Integer balance;

    public User(Integer identifier, String name, Integer balance) {
        this.identifier = identifier;
        setName(name);
        setBalance(balance);
    }

    public String getName() {
        return this.name;
    }

    public Integer getIdentifier() {
        return this.identifier;
    }

    public Integer getBalance() {
        return this.balance;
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
}
