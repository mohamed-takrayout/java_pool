package fr._42.printer.logic;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import com.beust.jcommander.Parameters;
import com.beust.jcommander.Parameter;
import com.diogonunes.jcdp.color.ColoredPrinter;
import com.diogonunes.jcdp.color.api.Ansi.BColor;
import com.diogonunes.jcdp.color.api.Ansi.FColor;

@Parameters(separators = "=")
public class Converter {

    private final int IMAGE_WIDTH = 16;
    private final int IMAGE_HEIGHT = 16;
    private final BufferedImage image;
    @Parameter(names = "--white", required = true)
    private static String whiteColor;
    @Parameter(names = "--black", required = true)
    private static String blackColor;

    public Converter(InputStream inputStream) throws IOException {
        this.image = ImageIO.read(inputStream);
    }

    private BColor getColor(String color) {
        return switch (color) {
            case "RED" ->
                BColor.RED;
            case "WHITE" ->
                BColor.WHITE;
            case "BLACK" ->
                BColor.BLACK;
            case "GREEN" ->
                BColor.GREEN;
            case "BLUE" ->
                BColor.BLUE;
            case "YELLOW" ->
                BColor.YELLOW;
            case "MAGENTA" ->
                BColor.MAGENTA;
            case "CYAN" ->
                BColor.CYAN;
            default ->
                BColor.NONE;
        };
    }

    public void converter() {
        ColoredPrinter printerForWhite = new ColoredPrinter.Builder(0, false)
                .background(getColor(whiteColor))
                .build();
        ColoredPrinter printerForBlack = new ColoredPrinter.Builder(0, false)
                .background(getColor(blackColor))
                .build();
        int currentPixelColor;

        for (int i = 0; i < IMAGE_HEIGHT; i++) {
            for (int j = 0; j < IMAGE_WIDTH; j++) {
                currentPixelColor = image.getRGB(j, i);
                if (currentPixelColor == Color.black.getRGB()) {
                    printerForBlack.print("  ");
                } else {
                    printerForWhite.print("  ");
                }
            }
            System.out.println();
        }
    }
}
