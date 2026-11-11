package fr._42.printer.logic;

public class PrinterWithPrefixImpl implements Printer {

    private String prefix = null;
    Renderer renderer;

    public PrinterWithPrefixImpl(Renderer renderer) {
        this.renderer = renderer;
    }

    @Override
    public void print(String str) {
        renderer.write(getPrefix() + " " + str);
    }

    public void setPrefix(String prefix) {
        if (prefix == null) {
            throw new NullPointerException("prefix must not be null");
        }
        this.prefix = prefix;
    }

    private String getPrefix() {
        if (prefix == null) {
            throw new NullPointerException("prefix must not be null");
        }
        return prefix;
    }

}
