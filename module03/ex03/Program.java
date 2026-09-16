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
        Thread[] consumerThreads = new Thread[threadsCount];
        for (int i = 0; i < threadsCount; i++) {
            consumerThreads[i] = new Thread(new Consumer(linkedBlockingQueue));
        }
        producerThread.start();
        for (Thread t : consumerThreads) {
            t.start();
        }
        for (Thread t : consumerThreads) {
            try {
                t.join();
            } catch (InterruptedException ex) {
                System.err.println("Exception " + ex.getClass().getName() + " : " + ex.getMessage());
            }
        }
        try {
            producerThread.join();
        } catch (InterruptedException ex) {
            System.err.println("Exception " + ex.getClass().getName() + " : " + ex.getMessage());
        }
    }
}
