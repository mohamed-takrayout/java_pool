package ex03;

public class ArgumentParser {

    private Integer threadsCount = 0;

    public ArgumentParser() {
    }

    public Integer getThreadsCount() {
        return threadsCount;
    }

    public boolean isParsed(String[] args) {
        if (args.length == 1 && args[0].startsWith("--threadsCount=") && args[0].length() > "--threadsCount=".length()) {
            threadsCount = Integer.valueOf(args[0].substring("--threadsCount=".length()));
        }
        if (threadsCount <= 0) {
            System.err.println("The threadsCount arg should be greater than 0");
            System.err.println("Usage : java Program --threadsCount=<integer_number>");
            return false;
        }
        return true;
    }
}
