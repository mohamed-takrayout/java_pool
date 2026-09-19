package fr._42.printer.app;

import fr._42.printer.logic.Converter;
import java.io.IOException;
import java.io.InputStream;
import com.beust.jcommander.JCommander;

public class Program {



    public static void main(String[] args) {
        Program program = new Program();
        try {
            InputStream inputStream = Program.class.getResourceAsStream("/resources/it.bmp");
            Converter converter = new Converter(inputStream);
            JCommander.newBuilder().addObject(converter).build().parse(args);
            converter.converter();
        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}
