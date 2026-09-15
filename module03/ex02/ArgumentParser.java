package ex02;

public class ArgumentParser {

    private Integer eachThreadArraySize = 0;
    private Integer threadsCount = 0;
    private Integer arraySize = 0;

    public ArgumentParser() {
    }

    public Integer getEachThreadArraySize() {
        return eachThreadArraySize;
    }

    public Integer getThreadsCount() {
        return threadsCount;
    }

    public Integer getArraySize() {
        return arraySize;
    }

    public boolean isParsed(String[] args) {
        if (args.length == 2 && args[0].startsWith("--arraySize=") && args[0].length() > "--arraySize=".length()) {
            arraySize = Integer.parseInt(args[0].substring("--arraySize=".length()));
        }
        if (arraySize <= 0 || arraySize > 2 * (int) Math.pow(10, 6)) {
            System.err.println("The max size of array should be greater than 0 and less or equal 2000000");
            System.err.println("Usage : java Program --arraySize=<integer_number> --threadsCount=<integer_number>");
            return false;
        }
        if (args.length == 2 && args[1].startsWith("--threadsCount=") && args[1].length() > "--threadsCount=".length()) {
            threadsCount = Integer.parseInt(args[1].substring("--threadsCount=".length()));
        }
        if (threadsCount <= 0 || threadsCount > arraySize) {
            System.err.println("The max threadsCount should be greater than 0 and less or equal arraySize");
            System.err.println("Usage : java Program --arraySize=<integer_number> --threadsCount=<integer_number>");
            return false;
        }
        eachThreadArraySize = arraySize / threadsCount;
        if (arraySize % threadsCount != 0) {
            eachThreadArraySize = eachThreadArraySize + (((arraySize % threadsCount) + eachThreadArraySize) / (threadsCount));
        }
        if (eachThreadArraySize > 1000 || arraySize % threadsCount + eachThreadArraySize > 1000) {
            System.err.println("Each thread should handle at max 1000 cell to be calculated");
            System.err.println("you should add more threads or give a smaller size for array");
            return false;
        }
        return true;
    }
}
