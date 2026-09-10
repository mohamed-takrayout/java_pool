package ex02;

public class Program {
    private static CommandLineService cli;

    public static void main(String[] args) {
        if (args.length < 1 || !args[0].startsWith("--current-folder=")) {
            System.out.println("Please provide a file path as an argument.");
            System.out.println("Usage: java Program --current-folder=absolute/path/to/folder");
            return;
        }
        java.nio.file.Path startPath = java.nio.file.Paths.get(args[0].substring("--current-folder=".length()));
        try {
            if (!java.nio.file.Files.isDirectory(startPath) || !startPath.isAbsolute()) {
                System.out.println("The specified path is not a directory or not an absolute path.");
                return;
            }
        } catch (java.lang.SecurityException e) {
            System.out.println("Exception while checking wither the path is a directory: " + e.getMessage());
            return;
        }
        cli = new CommandLineService(startPath);
        cli.runCommand();
    }
}