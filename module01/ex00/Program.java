package module01.ex00;

public class Program {
    private static void printUser(User user) {
        System.out.println("User name: " + user.getName() +
                ", Identifier: {" + user.getIdentifier() +
                "} with balance: " + user.getBalance() + " USD");
    }
    private static void printTransaction(Transaction transaction) {
        System.out.println("Transaction ID: " + transaction.getIdentifier() +
                ", Transfer Amount: " + transaction.getTransferAmount() + " USD" +
                ", Category: " + transaction.getCategory() +
                ", Sender: {" + transaction.getSender().getName() +
                "} Recipient: {" + transaction.getRecipient().getName() + "}");
    }
    public static void main(String[] args) {
        User alva = new User(1, "alva", 7777L);
        User negredo = new User(2, "negredo", 1L);

        System.out.println("Initial users:");
        printUser(alva);
        printUser(negredo);

        Transaction outgoing = new Transaction(alva, negredo, -1000L, Transaction.Category.DEBITS);
        Transaction incoming = new Transaction(negredo, alva, 500L, Transaction.Category.CREDITS);

        System.out.println("After transactions:");
        printTransaction(outgoing);
        printTransaction(incoming);
        printUser(alva);
        printUser(negredo);
    }
}