package module01.ex03;

import java.util.UUID;

public class Transaction {

    public enum Category{
        DEBITS,
        CREDITS,
    }

    private final UUID identifier;
    private User recipient;
    private User sender;
    private Category category;
    private int transferAmount;
    public Transaction next;
    public Transaction previous;

    private Transaction(UUID identifier){
        this.identifier = identifier;
    }

    public Transaction(User sender, User recipient, int transferAmount, Category category) throws Exception {
        setTransferAmount(transferAmount);
        setSender(sender);
        setRecipient(recipient);
        this.identifier = UUID.randomUUID();
        setCategory(category);

//        System.out.println("---------------------------------------------------------------");
//        System.out.println("Transaction N :" + getIdentifier());
//        System.out.println(" From User {"+ getSender().getName() +"} with ID : "+ getSender().getIdentifier());
//        System.out.println(" To User {"+ getRecipient().getName() +"} with ID : "+ getRecipient().getIdentifier());
//        System.out.println("of amount "+ getTransferAmount() + " USD as a category : " + getCategory());
//        System.out.println("---------------------------------------------------------------");
    }

    public Transaction getData(){
        return this;
    }
    private void setRecipient(User recipient)
    {
        this.recipient = recipient;
    }
    private void setSender(User sender) throws Exception {
        if(sender.getBalance() < transferAmount)
            throw new Exception("Not Enough money to send pleas try " + sender.getBalance() + " USD");
        this.sender = sender;
    }
    private void setCategory(Category category){
        this.category = category;
    }
    private void setTransferAmount(int transferAmount) throws Exception {
        if(transferAmount <= 0)
            throw new Exception("Pleas Enter A positive non null amount");
        this.transferAmount = transferAmount;
    }

    public UUID getIdentifier() {
        return this.identifier;
    }
    public int getTransferAmount(){
        return this.transferAmount;
    }
    public User getSender() {
        return sender;
    }
    public User getRecipient(){
        return this.recipient;
    }

    public Category getCategory() {
        return this.category;
    }

    public void printTransaction(){
        System.out.println("---------------------------------------------------------------");
        System.out.println("Transaction N :" + getIdentifier());
        System.out.println(" From User {"+ getSender().getName() +"} with ID : "+ getSender().getIdentifier());
        System.out.println(" To User {"+ getRecipient().getName() +"} with ID : "+ getRecipient().getIdentifier());
        System.out.println("of amount "+ getTransferAmount() + " USD as a category : " + getCategory());
        System.out.println("---------------------------------------------------------------");
    }
}
