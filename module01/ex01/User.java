package ex01;

public class User {
    private final int id;
    private String name;
    private Long balance;

    public User(String name, Long balance) {
        this.id = UserIdsGenerator.getInstance().generateId();
        setBalance(balance);
        setName(name);
    }

    public void setBalance(Long balance){
        if (balance == null || balance < 0) {
            System.err.println("Balance must be a non-null, non-negative value");
            System.exit(-1);
        }
        this.balance = balance;
    }

    public void setName(String name){
        if (name == null || name.trim().isEmpty()) {
            System.err.println("Name cannot be null or empty");
            System.exit(-1);
        }
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Long getBalance() {
        return balance;
    }

    public String toString(){
        return "Name: "+ getName() + " ID : " + getId() + " Balance : " + getBalance();
    }
}
