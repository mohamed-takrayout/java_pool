package module01.ex03;

import java.util.UUID;

public class TransactionsLinkedList implements TransactionsList {

    private TransactionNode begin;
    private TransactionNode end;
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
        TransactionNode trNode = new TransactionNode(tr);
        if (getEnd() == null)
        {
            setBegin(trNode);
            setEnd(trNode);
        }
        else{
            trNode.previous = this.getEnd();
            getEnd().next = trNode;
            this.setEnd(trNode);
        }
        size++;
    }

    /**
     * @param id
     */
    @Override
    public void removeTransaction(UUID id) {
        TransactionNode tmp = this.getBegin();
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
                    tmp.previous = null;
                }
                else if (tmp == getBegin()){
                    setBegin(tmp.next);
                    getBegin().previous = null;
                    tmp.next = null;
                }
                else{
                    tmp.previous.next = tmp.next;
                    tmp.next.previous = tmp.previous;
                    tmp.next = null;
                    tmp.previous = null;
                }
                size--;
                break;
            }
            tmp = tmp.next;
        }
    }

    /**
     * @return an array of transactions converted from linked list
     */
    @Override
    public Transaction[] toArray() {
        Transaction[] trs = new Transaction[size];
        TransactionNode tmp = this.getBegin();
        int i = 0;
        while (tmp != null)
        {
            trs[i++] = tmp.getData();
            tmp = tmp.next;
        }
        return trs;
    }

    /**
     * getters
     * */
    public TransactionNode getEnd() {
        return this.end;
    }
    public TransactionNode getBegin(){
        return this.begin;
    }
    /**
     * setters
     */
    private void setBegin(TransactionNode begin){
        this.begin = begin;
    }
    private void setEnd(TransactionNode end){
        this.end = end;
    }
}
