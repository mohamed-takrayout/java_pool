package fr._42.printer.logic;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;

public class Converter {

    private final int IMAGE_WIDTH = 16;
    private final int IMAGE_HEIGHT = 16;
    private Path path;
    private char whiteColor;
    private char blackColor;
    private final BufferedImage image;

    public Converter(Path path, char whiteColor, char blackColor) throws IOException {
        this.path = path;
        this.whiteColor = whiteColor;
        this.blackColor = blackColor;
        File imageFile = this.path.toFile();
        this.image = ImageIO.read(imageFile);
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
