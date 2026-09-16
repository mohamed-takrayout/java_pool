package ex03;

import java.net.URISyntaxException;

public class Producer implements Runnable {

    private final java.util.concurrent.LinkedBlockingQueue<java.net.URL> linkedBlockingQueue;
    private java.util.Scanner scanner;
    private final String FILES_URLS = "files_urls.txt";

    public Producer(java.util.concurrent.LinkedBlockingQueue<java.net.URL> linkedBlockingQueue) {
        this.linkedBlockingQueue = linkedBlockingQueue;
    }

    public void run() {
        java.io.File files_urls = new java.io.File(FILES_URLS);
        try {
            String line;
            scanner = new java.util.Scanner(files_urls);
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                String[] links = line.split(" ");
                for (String lnk : links) {
                    java.net.URL url;
                    try {
                        url = new java.net.URI(lnk).toURL();
                        linkedBlockingQueue.put(url);
                        // System.out.println("adding link to producer queue :"+ url.toString());
                    } catch (java.net.MalformedURLException | InterruptedException ex) {
                        System.getLogger(Program.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                    } catch (URISyntaxException ex) {
                        System.getLogger(Producer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                    }
                }
            }
        } catch (java.io.FileNotFoundException ex) {
            System.getLogger(Program.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);// to remove this log
        }
    }
}
