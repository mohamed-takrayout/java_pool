package ex03;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.LinkedBlockingQueue;

public class Consumer implements Runnable {

    private final LinkedBlockingQueue<URL> linkedBlockingQueue;

    public Consumer(LinkedBlockingQueue<URL> linkedBlockingQueue) {
        this.linkedBlockingQueue = linkedBlockingQueue;
    }

    @Override
    public void run() {
        Path upload = Paths.get("upload");
        try {
            Files.createDirectories(upload);
        } catch (IOException ex) {
            System.getLogger(Consumer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return;
        }
        try {
            while (true) {
                URL linkUrl = linkedBlockingQueue.take();
                if (Producer.POISON_PILL.equals(linkUrl)) {
                    return;
                }
                int currentFileNumber = Program.fileNumber.getAndIncrement();
                String fileName = Paths.get(linkUrl.getPath()).getFileName().toString();
                System.out.println(Thread.currentThread().getName() + " start download file number "
                        + currentFileNumber + " with name " + fileName);

                try (java.io.InputStream inputStream = linkUrl.openStream()) {
                    Files.copy(inputStream, upload.resolve(fileName),
                            java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    System.out.println(Thread.currentThread().getName() + " finish download file number "
                            + currentFileNumber + " with name " + fileName);
                } catch (IOException ex) {
                    System.err.println("Error while trying to download file number " + currentFileNumber);
                    System.getLogger(Consumer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            System.getLogger(Consumer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
