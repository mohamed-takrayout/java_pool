package module01.ex03;

public class User {
    private final int identifier;
    private String name;
    private int balance;
    private final TransactionsList transactions;

    public User(String name, int balance) {
        this.setBalance(balance);
        this.setName(name);
        this.identifier = UserIdsGenerator.getInstance().generateId();
        this.transactions = new TransactionsLinkedList();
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

    public void makeTransaction(User recipient, int amount){
        try{
            if (recipient == this)
                throw new Exception("Not valid transaction: you can not transfer to your self");
            transactions.addTransaction(new Transaction(this, recipient, amount, Transaction.Category.DEBITS));
            recipient.transactions.addTransaction(new Transaction(this, recipient, amount, Transaction.Category.CREDITS));
            this.setBalance(this.balance - amount);
            recipient.setBalance(recipient.balance + amount);
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    @Override
    public String toString(){
        return "Name: "+ getName() + " ID : " + getIdentifier() + " Balance : " + getBalance();
    }

    public TransactionsLinkedList getTransactionList() {
        return (TransactionsLinkedList) transactions;
    }
    public void printTransactions(){
        TransactionNode tmp = getTransactionList().getBegin();
        if (tmp == null){
            System.out.println("no transactions for the user "+ this.getName()+" yet!!!!");
        }
        while (tmp != null){
            tmp.getData().printTransaction();
            tmp = tmp.next;
        }
    }

//    public void setTransactionList(TransactionsList transactionList) {
//        this.transactionList = transactionList;
//    }
}
