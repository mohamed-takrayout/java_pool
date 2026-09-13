package ex01;

public class Program {
    private static Integer count = 0;
    private static Object lock = new Object();
    private static boolean isHen = false;

    private static java.lang.Thread egg = new Thread(() -> {
        for (int i = 0; i < count; i++) {
            synchronized (lock) {
                while (isHen) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                    }
                }
                System.out.println("Egg");
                isHen = true;
                lock.notifyAll();
            }
        }
    });
    private static java.lang.Thread hen = new Thread(new Runnable() {
        public void run() {
            for (int i = 0; i < count; i++) {
                synchronized (lock) {
                    while (!isHen) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                        }
                    }
                    System.out.println("Hen");
                    isHen = false;
                    lock.notifyAll();
                }
            }
        }
    });

    public static void main(String[] args) throws InterruptedException {
        if (args.length == 1 && args[0].startsWith("--count=") && args[0].length() > 8) {
            count = Integer.parseInt(args[0].substring("--count=".length()));
        }
        if (count <= 0) {
            System.err.println("Usage : java Program --count=<non_null_integer_number>");
            return;
        }
        egg.start();
        hen.start();
        egg.join();
        hen.join();
    }
}
