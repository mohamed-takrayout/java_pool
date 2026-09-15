package ex02;

public class Adder extends Thread {
    private Integer startIndex;
    private Integer endIndex;
    private Integer[] dataArray;
    private Integer threadId;
    private Long sum = 0L;

    public Adder(Integer threadId, Integer startIndex, Integer endIndex, Integer[] data) {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.dataArray = data;
        this.threadId = threadId;
    }

    public void run() {
        for (int i = startIndex; i <= endIndex; i++) {
            sum += dataArray[i];
        }
        System.out.printf("Thread %d: from %d to %d sum is %d \n", this.threadId, getStartIndex(),
                    getEndIndex(), getSum());
    }

    public Long getSum() {
        return sum;
    }

    private Integer getStartIndex() {
        return startIndex;
    }

    private Integer getEndIndex() {
        return endIndex;
    }
}
