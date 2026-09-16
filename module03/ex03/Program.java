package ex03;

import java.util.concurrent.atomic.AtomicInteger;

public class Program {

    private static final ArgumentParser parser = new ArgumentParser();
    private static Integer threadsCount;
    private static final java.util.concurrent.LinkedBlockingQueue<java.net.URL> linkedBlockingQueue = new java.util.concurrent.LinkedBlockingQueue<>(10);
    static AtomicInteger fileNumber = new AtomicInteger(1);

    public static void main(String[] args) {
        if (!parser.isParsed(args)) {
            return;
        }
        threadsCount = parser.getThreadsCount();
        Thread producerThread = new Thread(new Producer(linkedBlockingQueue, threadsCount));
        java.util.LinkedList<Thread> consumerThreads = new java.util.LinkedList<>();
        for (int i = 0; i < threadsCount; i++) {
            consumerThreads.add(new Thread(new Consumer(linkedBlockingQueue)));
        }
        producerThread.start();
        for (Thread t : consumerThreads) {
            t.start();
        }
        for (Thread t : consumerThreads) {
            try {
                t.join();
            } catch (InterruptedException ex) {
                System.getLogger(Program.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        try {
            producerThread.join();
        } catch (InterruptedException ex) {
            System.getLogger(Program.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
