package fr._42.printer.logic;

import java.time.LocalDateTime;

public class PrinterWithDateTimeImpl implements Printer {

    Renderer renderer;
    LocalDateTime dateTime;

    public PrinterWithDateTimeImpl(Renderer renderer) {
        this.renderer = renderer;
    }

    @Override
    public void print(String str) {
        renderer.write(str + " " + LocalDateTime.now());
    }
}
