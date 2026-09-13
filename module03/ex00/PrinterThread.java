package ex00;

public class PrinterThread extends java.lang.Thread {
    private String str;
    private Integer counter;

    public PrinterThread(String str, Integer counter) {
        this.str = str;
        this.counter = counter;
    }

    public void run() {
        while (counter > 0) {
            System.out.println(str);
            counter--;
        }
    }
}