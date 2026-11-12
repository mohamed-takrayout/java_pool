package fr._42.printer.app;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import fr._42.printer.logic.Printer;
import fr._42.printer.logic.PrinterWithPrefixImpl;

public class Program {

    public static void main(String[] args) {
        try {
            // PreProcessor preProcessor = new PreProcessorToUpperImpl();
            // Renderer renderer = new RendererErrImpl(preProcessor);
            // PrinterWithPrefixImpl printer = new PrinterWithPrefixImpl(renderer);
            // printer.setPrefix("Prefix1");
            // printer.print("Hello!");
            ApplicationContext context = new ClassPathXmlApplicationContext("context.xml");
            Printer pr = context.getBean("printerWithPrefixBean", Printer.class);
            ((PrinterWithPrefixImpl) pr).setPrefix("Prefix2");
            pr.print("Hello!");
        } catch (BeansException e) {
            System.err.println(e.getMessage());
        }

    }
}
