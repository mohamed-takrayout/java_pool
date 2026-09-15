package ex02;

public class Program {

    private static Integer arraySize = 0;
    private static Integer threadsCount = 0;
    private static Integer eachThreadArraySize = 0;
    private static ArgumentParser parser = new ArgumentParser();
    private static Long sumWithOutThreads = 0L;
    private static Long sumWithThreads = 0L;

    public static void main(String[] args) throws InterruptedException {
        Integer[] randomData;
        if (!parser.isParsed(args)) {
            return;
        }
        arraySize = parser.getArraySize();
        threadsCount = parser.getThreadsCount();
        eachThreadArraySize = parser.getEachThreadArraySize();
        randomData = new Integer[arraySize];
        for (int i = 0; i < randomData.length; i++) {
            randomData[i] = (int) (Math.random() * (10));
        }
        for (int i : randomData) {
            sumWithOutThreads += i;
        }
        System.out.println("Sum: " + sumWithOutThreads);
        Adder[] adderArray = new Adder[threadsCount];
        int startIndex = 0;
        int endIndex = eachThreadArraySize - 1;
        for (int i = 0; i < threadsCount; i++) {
            adderArray[i] = new Adder(i + 1, startIndex, endIndex, randomData);
            startIndex = endIndex + 1;
            if (i + 2 == threadsCount) {
                endIndex = randomData.length - 1;
            } else {
                endIndex = startIndex + eachThreadArraySize - 1;
            }
        }

        for (Adder t : adderArray) {
            t.start();
        }
        for (Adder t : adderArray) {
            t.join();
        }
        for (int i = 0; i < threadsCount; i++) {
            sumWithThreads += adderArray[i].getSum();
        }
        System.out.println("Sum by threads: " + sumWithThreads);

    }
}
