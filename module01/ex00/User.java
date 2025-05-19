package module01.ex00;

import java.util.UUID;

public class User {
    private final UUID identifier;
    private String name;
    private Long balance;


    public User(String name, Long balance){
        this.identifier = UUID.randomUUID();
        setName(name);
        setBalance(balance);
    }
    //getters
    public String getName(){
        return this.name;
    }
    public UUID getIdentifier(){
        return this.identifier;
    }
    public Long getBalance(){
        return this.balance;
    }
    //setters
    void setBalance(Long balance){
        this.balance = balance;
    }
    void setName(String name){
        this.name = name;
    }

    public void makeTransaction(User recipient, Long amount, Transaction.Category category ){
        try{
            if (recipient == this)
                throw new Exception("Not valid transaction: you can not transfer to your self");
            new Transaction(this, recipient, amount, category);
            this.setBalance(this.balance - amount);
            recipient.setBalance(recipient.balance + amount);
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    @Override
    public String toString(){
        return "User name : " + getName() + " Identifier : {" + getIdentifier() + "} with balance : " + getBalance() +"USD";
    }
}
