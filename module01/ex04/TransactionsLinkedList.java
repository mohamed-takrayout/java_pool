package module01.ex04;

import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class TransactionsLinkedList implements TransactionsList {

    private Transaction begin;
    private Transaction end;
    private int size;

    public TransactionsLinkedList() {
        this.begin = null;
        this.end = null;
        this.size = 0;
    }
    /**
     * @param tr
     */
    @Override
    public void addTransaction(Transaction tr) {
        if (getEnd() == null)
        {
            setBegin(tr);
            setEnd(tr);
        }
        else{
            tr.previous = this.getEnd();
            getEnd().next = tr;
            this.setEnd(tr);
        }
        size++;
    }

    /**
     * @param id
     */
    @Override
    public void removeTransaction(UUID id) {
        Transaction tmp = this.getBegin();
        while (tmp != null){
            if (tmp.getData().getIdentifier().equals(id))
            {
                if (tmp == getEnd() && tmp == getBegin()){
                    setBegin(null);
                    setEnd(null);
                }
                else if (tmp == getEnd())
                {
                    setEnd(tmp.previous);
                    getEnd().next = null;
                }
                else if (tmp == getBegin()){
                    setBegin(tmp.next);
                    getBegin().previous = null;
                }
                else{
                    tmp.previous.next = tmp.next;
                    tmp.next.previous = tmp.previous;
                }
                tmp.next = null;
                tmp.previous = null;
                System.out.println("You are deleting the transaction : {{{{{{{");
                tmp.getData().printTransaction();
                System.out.println("}}}}}}}}");
                size--;
                break;
            }
            tmp = tmp.next;
        }
        if (tmp == null){
            throw new TransactionNotFoundException("Error there is no transaction with the id ["+id+"]");
        }
    }

    /**
     * @return an array of transactions converted from linked list
     */
    @Override
    public Transaction[] toArray() {
        Transaction[] trs = new Transaction[size];
        Transaction tmp = this.getBegin();
        int i = 0;
        while (tmp != null)
        {
            trs[i++] = tmp.getData();
            tmp = tmp.next;
        }
        return trs;
    }

    /**
     * @param transactionId  :  the id of the transaction to look for
     * @return return the object of the transaction if founded else return null
     */
    @Nullable
    public Transaction find(UUID transactionId){
        Transaction tmp = this.getBegin();
        while (tmp != null){
            if (tmp.getIdentifier() == transactionId)
                break;
            tmp = tmp.next;
        }
        return tmp;
    }

    /**
     * getters
     * */
    public Transaction getEnd() {
        return this.end;
    }
    public Transaction getBegin(){
        return this.begin;
    }
    /**
     * setters
     */
    private void setBegin(Transaction begin){
        this.begin = begin;
    }
    private void setEnd(Transaction end){
        this.end = end;
    }
}
