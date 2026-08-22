package module01.ex00;

public class User {
    private final Integer identifier;
    private String name;
    private Long balance;


    public User(Integer identifier, String name, Long balance) {
        this.identifier = identifier;
        setName(name);
        setBalance(balance);
    }

    //getters
    public String getName(){
        return this.name;
    }

    public Integer getIdentifier(){
        return this.identifier;
    }

    public Long getBalance(){
        return this.balance;
    }

    //setters
    public void setBalance(Long balance){
        if (balance == null || balance < 0) {
            System.err.println("Balance must be a non-null, non-negative value");
            System.exit(1);
        }
        this.balance = balance;
    }

    public void setName(String name){
        if (name == null || name.trim().isEmpty()) {
            System.err.println("Name cannot be null or empty");
            System.exit(1);
        }
        this.name = name;
    }

}
