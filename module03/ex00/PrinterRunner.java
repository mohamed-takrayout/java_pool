package ex00;

public class PrinterRunner implements java.lang.Runnable {
    Integer counter = 0;
    String str;

    public PrinterRunner(String str, Integer counter) {
        this.counter = counter;
        this.str = str;
    }

    public void run() {
        while (counter > 0) {
            System.out.println(str);
            counter--;
        }
    }
}
