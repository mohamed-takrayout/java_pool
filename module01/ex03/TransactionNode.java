package module01.ex03;

public class TransactionNode {
    private Transaction data;
    public TransactionNode next;
    public TransactionNode previous;
    public TransactionNode(Transaction data)
    {
        this.data = data;
        this.next = null;
        this.previous = null;
    }
    public Transaction getData(){
        return this.data;
    }
}
