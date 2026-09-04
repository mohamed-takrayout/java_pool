package ex05;

public class Program {
    private static Menu menu;
    public static void main(String[] args) {
        if (args.length == 0 || !args[0].equals("--profile=dev") && !args[0].equals("--profile=default")) {
            System.out.println("Incorrect argument!");
            System.out.println("Add '--profile=default' or '--profile=dev'");
        } else {
            if (args[0].equals("--profile=dev")) {
                menu = new Menu("--profile=dev");
            } else {
                menu = new Menu("--profile=default");
            }
            menu.run();
        }
    }
}
