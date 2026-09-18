package fr._42.printer.app;

public class ArgumentParser {

    private char whiteColor = '\0';
    private char blackColor = '\0';

    public ArgumentParser() {
    }

    public boolean isParsed(String[] args) {
        if (args.length == 2 && args[0].startsWith("--whiteColor=") && args[0].length() > "--whiteColor=".length()) {
            if (args[0].substring("--whiteColor=".length()).length() == 1) {
                whiteColor = args[0].substring("--whiteColor=".length()).charAt(0);
            }
        }
        if (args.length == 2 && args[1].startsWith("--blackColor=") && args[1].length() > "--blackColor=".length()) {
            if (args[1].substring("--blackColor=".length()).length() == 1) {
                blackColor = args[1].substring("--whiteColor=".length()).charAt(0);
            }
        }
        if (whiteColor == '\0' || blackColor == '\0') {
            System.err.println("The whiteColor and blackColor args should be one char length");
            System.err.println("Usage : java Program --whiteColor=<char> --blackColor=<char>");
            return false;
        }
        return true;
    }

    public char getWhiteColor() {
        return whiteColor;
    }

    public char getBlackColor() {
        return blackColor;
    }
}
