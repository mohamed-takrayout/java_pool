package fr._42.processors;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Set;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.Filer;
import javax.annotation.processing.Processor;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic;
import javax.tools.StandardLocation;

import com.google.auto.service.AutoService;

import fr._42.annotations.HtmlForm;
import fr._42.annotations.HtmlInput;

@AutoService(Processor.class)
@SupportedAnnotationTypes("fr._42.annotations.HtmlForm")
public final class HtmlProcessor extends AbstractProcessor {

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment round) {
        if (round.processingOver()) {
            return false;
        }
        for (Element element : round.getElementsAnnotatedWith(HtmlForm.class)) {
            Filer filer = processingEnv.getFiler();
            HtmlForm form = element.getAnnotation(HtmlForm.class);
            try (Writer out = new OutputStreamWriter(
                    filer.createResource(StandardLocation.CLASS_OUTPUT, "", form.fileName(), element).openOutputStream(),
                    StandardCharsets.UTF_8)) {
                out.write("<form action = \"" + esc(form.action()) + "\" method = \"" + esc(form.method()) + "\">\n");
                for (Element field : element.getEnclosedElements()) {
                    HtmlInput input = field.getAnnotation(HtmlInput.class);
                    if (input != null) {
                        out.write("<input type = \"" + esc(input.type()) + "\" name = \"" + esc(input.name())
                                + "\" placeholder = \"" + esc(input.placeholder()) + "\">\n");
                    }
                }
                out.write("<input type = \"submit\" value = \"Send\">\n</form>\n");
            } catch (IOException e) {
                processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, e.getMessage(), element);
            }
        }
        return true;
    }

    private static String esc(String value) {
        return value.replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;");
    }

    @Override
    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latest();
    }
}
