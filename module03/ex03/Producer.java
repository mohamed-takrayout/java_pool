package ex03;

import java.net.URISyntaxException;
import java.net.URL;
import java.util.Scanner;
import java.util.concurrent.LinkedBlockingQueue;

public class Producer implements Runnable {

    static final URL POISON_PILL;
    private static final String FILES_URLS = "files_urls.txt";
    private final LinkedBlockingQueue<URL> linkedBlockingQueue;
    private final int consumersCount;

    static {
        try {
            POISON_PILL = new java.net.URI("file:///producer-finished").toURL();
        } catch (URISyntaxException | java.net.MalformedURLException ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }

    public Producer(LinkedBlockingQueue<URL> linkedBlockingQueue, int consumersCount) {
        this.linkedBlockingQueue = linkedBlockingQueue;
        this.consumersCount = consumersCount;
    }

    @Override
    public void run() {
        java.io.File files_urls = new java.io.File(FILES_URLS);
        try (Scanner scanner = new Scanner(files_urls)) {
            String line;
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                String[] links = line.trim().split("\\s+");
                for (String lnk : links) {
                    if (lnk.isEmpty()) {
                        continue;
                    }
                    try {
                        URL url = new java.net.URI(lnk).toURL();
                        linkedBlockingQueue.put(url);
                    } catch (java.net.MalformedURLException ex) {
                        System.getLogger(Program.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                    } catch (URISyntaxException ex) {
                        System.getLogger(Producer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                    }
                }
            }
        } catch (java.io.FileNotFoundException ex) {
            System.getLogger(Producer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            System.getLogger(Producer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            sendPoisonPills();
        }
    }

    private void sendPoisonPills() {
        boolean interrupted = false;
        for (int i = 0; i < consumersCount; i++) {
            boolean added = false;
            while (!added) {
                try {
                    linkedBlockingQueue.put(POISON_PILL);
                    added = true;
                } catch (InterruptedException ex) {
                    interrupted = true;
                }
            }
        }
        if (interrupted) {
            Thread.currentThread().interrupt();
        }
    }
}
