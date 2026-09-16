package ex03;

import java.io.IOException;

public class Consumer implements Runnable {

    private java.util.concurrent.LinkedBlockingQueue<java.net.URL> linkedBlockingQueue;

    public Consumer(java.util.concurrent.LinkedBlockingQueue<java.net.URL> linkedBlockingQueue) {
        this.linkedBlockingQueue = linkedBlockingQueue;
    }
    private Integer currentFileNumber;

    public void run() {
        java.nio.file.Path upload = java.nio.file.Paths.get("../upload");
        if (!java.nio.file.Files.exists(upload)) {
            try {
                java.nio.file.Files.createDirectory(upload);
            } catch (IOException ex) {
                System.getLogger(Consumer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        while (true) {
            currentFileNumber = Program.fileNumber.get();
            java.io.InputStream inputStream = null;
            try {
                java.net.URL linkUrl = linkedBlockingQueue.take();
                // System.out.println("removing link from consumer queue :" + linkUrl.toString());

                String[] fileName = linkUrl.toString().split("/");
                System.out.println(Thread.currentThread().getName() + " start download file number " + currentFileNumber + " with name " + fileName[fileName.length - 1]);
                inputStream = linkUrl.openStream();
                java.nio.file.Files.copy(inputStream, new java.io.File("upload/" + fileName[fileName.length - 1]).toPath());
                System.out.println(Thread.currentThread().getName() + " finish download file number " + currentFileNumber + " with name " + fileName[fileName.length - 1]);
            } catch (InterruptedException | IOException ex) {
                System.err.println("Error while trying to download file number " + currentFileNumber);
                System.out.println(ex);
                ex.printStackTrace();
            } finally {
                try {
                    if (inputStream != null) {
                        inputStream.close();
                        break;
                    }
                } catch (IOException ex) {
                    System.getLogger(Consumer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
                Program.fileNumber.incrementAndGet();
            }
        }

    }
}
