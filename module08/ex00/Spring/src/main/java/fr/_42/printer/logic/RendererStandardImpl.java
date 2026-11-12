package fr._42.printer.logic;

public class RendererStandardImpl implements Renderer {

    private PreProcessor preProcessor;

    public RendererStandardImpl(PreProcessor preProcessor) {
        this.preProcessor = preProcessor;
    }

    @Override
    public void write(String str) {
        System.out.println(preProcessor.processString(str));
    }

}
