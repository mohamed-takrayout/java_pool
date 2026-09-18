package fr._42.printer.logic;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class Converter {

    private final int IMAGE_WIDTH = 16;
    private final int IMAGE_HEIGHT = 16;
    private char whiteColor;
    private char blackColor;
    private final BufferedImage image;

    public Converter(InputStream inputStream, char whiteColor, char blackColor) throws IOException {
        this.whiteColor = whiteColor;
        this.blackColor = blackColor;
        this.image = ImageIO.read(inputStream);
    }

    public char[][] converter() {
        char[][] arrayCharacters = new char[IMAGE_HEIGHT][IMAGE_WIDTH];
        int pixelColor;
        for (int i = 0; i < IMAGE_HEIGHT; i++) {
            for (int j = 0; j < IMAGE_WIDTH; j++) {
                pixelColor = image.getRGB(j, i);
                if (pixelColor == Color.black.getRGB()) {
                    arrayCharacters[i][j] = blackColor;
                } else {
                    arrayCharacters[i][j] = whiteColor;
                }
            }
        }
        return arrayCharacters;
    }
}
