package module01.ex04;

public class Program {
    public static void main(String[] args){
        TransactionsService trService = new TransactionsService();
        User alva = trService.addUser("alva", 100);
        User negro = trService.addUser("negro", 100);



        trService.performTransferTransaction(alva.getIdentifier(), negro.getIdentifier(), 10);
        trService.performTransferTransaction(alva.getIdentifier(), negro.getIdentifier(), 5);
        trService.performTransferTransaction(alva.getIdentifier(), negro.getIdentifier(), 1);
        System.out.println("******************alva transactions*******************");
        alva.printTransactions();

        System.out.println("******************negro transactions*******************");
        negro.printTransactions();
        System.out.println("*******************alva details******************");
        System.out.println(alva);
        System.out.println("*******************negro details******************");
        System.out.println(negro);
        try{
            trService.removeTransaction(alva.getIdentifier(), alva.getTransactionList().getBegin().getIdentifier());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        Transaction[] trs = trService.unpairedTransactions(negro.getIdentifier());
        System.out.println("(((((((((((((((((((((((((((((((((((((((((");

        for (Transaction tr : trs) {
            tr.printTransaction();
        }
    }
}
