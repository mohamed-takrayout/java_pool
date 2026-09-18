package fr._42.printer.app;

import fr._42.printer.logic.Converter;
import java.io.IOException;
import java.io.InputStream;

public class Program {

    private final static ArgumentParser PARSER = new ArgumentParser();

    public static void main(String[] args) {
        if (!PARSER.isParsed(args)) {
            return;
        }
        try {
            InputStream inputStream = Program.class.getResourceAsStream("/resources/it.bmp");
            Converter converter = new Converter(inputStream, PARSER.getWhiteColor(), PARSER.getBlackColor());
            char[][] data = converter.converter();
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 16; j++) {
                    System.out.print(data[i][j]);
                }
                System.out.println("");
            }
        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}
