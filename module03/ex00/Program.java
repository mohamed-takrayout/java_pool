package ex00;

public class Program {
    private static Integer count = 0;

    public static void main(String[] args) throws InterruptedException {
        PrinterThread egg;
        java.lang.Thread hen;
        if (args.length == 1 && args[0].startsWith("--count=") && args[0].length() > 8) {
            count = Integer.parseInt(args[0].substring("--count=".length()));

        }
        if (count <= 0) {
            System.err.println("Usage : java Program --count=<non_null_integer_number>");
            return;
        }
        egg = new PrinterThread("Egg", count);
        hen = new java.lang.Thread(new PrinterRunner("Hen", count));
        hen.start();
        egg.start();
        hen.join();
        egg.join();
        for (int i = count; i > 0; i--) {
            System.out.println("Human");
        }
    }
}