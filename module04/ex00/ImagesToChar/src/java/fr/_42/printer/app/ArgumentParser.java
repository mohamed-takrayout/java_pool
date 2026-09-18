package fr._42.printer.app;

import java.nio.file.Path;

public class ArgumentParser {

    private char whiteColor = '\0';
    private char blackColor = '\0';
    private Path imagePath = null;

    public ArgumentParser() {
    }

    public boolean isParsed(String[] args) {
        if (args.length == 3 && args[0].startsWith("--whiteColor=") && args[0].length() > "--whiteColor=".length()) {
            if (args[0].substring("--whiteColor=".length()).length() == 1) {
                whiteColor = args[0].substring("--whiteColor=".length()).charAt(0);
            }
        }
        if (args.length == 3 && args[1].startsWith("--blackColor=") && args[1].length() > "--blackColor=".length()) {
            if (args[1].substring("--blackColor=".length()).length() == 1) {
                blackColor = args[1].substring("--whiteColor=".length()).charAt(0);
            }
        }
        if (args.length == 3 && args[2].startsWith("--imagePath=") && args[2].length() > "--imagePath=".length()) {
            String tmpPathString = args[2].substring("--imagePath=".length());
            imagePath = Path.of(tmpPathString);
            if (!imagePath.isAbsolute()) {
                imagePath = imagePath.normalize();
                if (!imagePath.isAbsolute()) {
                    imagePath = null;
                }
            }
        }
        if (whiteColor == '\0' || blackColor == '\0' || imagePath == null) {
            System.err.println("The whiteColor ,blackColor args should be one char length and imagePath should be a valid path");
            System.err.println("Usage : java Program --whiteColor=<char> --blackColor=<char> --imagePath=<path_to_image>");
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

    public Path getImagePath() {
        return imagePath;
    }
}
