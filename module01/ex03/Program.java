package module01.ex03;

import java.util.UUID;

public class Program {
    public static void main(String[] args){
        User alva = new User("alva", 100);
        User negro = new User("negro", 100);
        alva.makeTransaction(negro, 10);
        alva.makeTransaction(negro, 5);
        alva.makeTransaction(negro, 1);
        alva.printTransactions();
        negro.printTransactions();
        System.out.println(alva);
        System.out.println(negro);
        try{
            alva.getTransactionList().removeTransaction(alva.getTransactionList().getEnd().getData().getIdentifier());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        Transaction[] trs = alva.getTransactionList().toArray();
        System.out.println("(((((((((((((((((((((((((((((((((((((((((");

        for (Transaction tr : trs) {
            tr.printTransaction();
        }
    }
}
