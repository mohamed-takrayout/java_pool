package fr._42.printer.app;

import java.io.IOException;
import fr._42.printer.logic.Converter;

public class Program {

    private final static ArgumentParser PARSER = new ArgumentParser();

    public static void main(String[] args) {
        if (!PARSER.isParsed(args)) {
            return;
        }
        try {
            Converter converter = new Converter(PARSER.getImagePath(), PARSER.getWhiteColor(), PARSER.getBlackColor());
            char[][] data = converter.converter();
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 16; j++) {
                    System.out.print(data[i][j]);
                }
                System.out.println("");
            }
        } catch (IOException ex) {
            System.out.println("Exception " + ex.getClass().getName() + ": " + ex);
        }
    }
}
