package module01.ex04;

import java.util.UUID;

public interface TransactionsList {
    void addTransaction(Transaction tr);
    void removeTransaction(UUID id);
    Transaction[] toArray();
}
