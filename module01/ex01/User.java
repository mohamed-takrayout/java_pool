package module01.ex01;

public class User {
    private final int identifier;
    private String name;
    private int balance;

    public User(String name, int balance) {
        this.setBalance(balance);
        this.setName(name);
        this.identifier = UserIdsGenerator.getInstance().generateId();
    }


    /*Setters*/
    private void setBalance(int balance) {
        this.balance = balance;
    }

    private void setName(String name) {
        this.name = name;
    }

    /*Getters*/
    public int getIdentifier() {
        return identifier;
    }
    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    @Override
    public String toString(){
        return "Name: "+ getName() + " ID : " + getIdentifier() + " Balance : " + getBalance();
    }
}
