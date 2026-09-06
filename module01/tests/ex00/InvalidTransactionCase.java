package module01.tests.ex00;

import ex00.Transaction;
import ex00.User;

public class InvalidTransactionCase {
    public static void main(String[] args) {
        User sender = new User(1, "A", 100L);
        User recipient = new User(2, "B", 50L);
        new Transaction(null, recipient, 10L, Transaction.Category.CREDITS);
    }
}
