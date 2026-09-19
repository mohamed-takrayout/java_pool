package fr._42.printer.logic;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import com.beust.jcommander.Parameters;
import com.beust.jcommander.Parameter;
import com.diogonunes.jcolor.Attribute;
import static com.diogonunes.jcolor.Ansi.colorize;
import static com.diogonunes.jcolor.Attribute.*;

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

    private Color getColor(String color) {
        return switch (color) {
            case "RED" ->
                Color.RED;
            case "WHITE" ->
                Color.WHITE;
            case "BLACK" ->
                Color.BLACK;
            case "GREEN" ->
                Color.GREEN;
            case "BLUE" ->
                Color.BLUE;
            case "YELLOW" ->
                Color.YELLOW;
            case "ORANGE" ->
                Color.ORANGE;
            default ->
                Color.BLACK;
        };
    }

    public void converter() {
        System.out.println("White :" + whiteColor);
        System.out.println("Black :" + blackColor);
        int currentPixelColor;
        Attribute backgroundColor;
        for (int i = 0; i < IMAGE_HEIGHT; i++) {
            for (int j = 0; j < IMAGE_WIDTH; j++) {
                currentPixelColor = image.getRGB(j, i);
                if (currentPixelColor == Color.black.getRGB()) {
                    backgroundColor = BACK_COLOR(
                            getColor(blackColor).getRed(),
                            getColor(blackColor).getGreen(),
                            getColor(blackColor).getBlue()
                    );
                } else {
                    backgroundColor = BACK_COLOR(
                            getColor(whiteColor).getRed(),
                            getColor(whiteColor).getGreen(),
                            getColor(whiteColor).getBlue()
                    );
                }
                System.out.print(colorize("  ", backgroundColor));
            }
            System.out.println();
        }
    }
}
