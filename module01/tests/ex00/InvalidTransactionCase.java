package module01.tests.ex00;

import module01.ex00.Transaction;
import module01.ex00.User;

public class InvalidTransactionCase {
    public static void main(String[] args) {
        User sender = new User(1, "Alice", 100L);
        User recipient = new User(2, "Bob", 50L);
        new Transaction(null, recipient, 10L, Transaction.Category.CREDITS);
    }
}
