package fr._42.annotations;

import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class HtmlProcessorTest {

    @TempDir
    Path tempDir;

    @Test
    void generatesHtmlFromAnnotatedType() throws IOException {
        Path classes = Files.createDirectory(tempDir.resolve("classes"));
        String source = """
                package generated;

                import fr._42.annotations.HtmlForm;
                import fr._42.annotations.HtmlInput;

                @HtmlForm(fileName = "generated.html", action = "/users", method = "post")
                class Form {
                    @HtmlInput(type = "text", name = "first", placeholder = "First & Name")
                    private String first;
                    @HtmlInput(type = "password", name = "secret")
                    private String secret;
                }
                """;

        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        assertTrue(compiler != null, "A JDK compiler is required");
        try (StandardJavaFileManager fileManager = compiler.getStandardFileManager(
                diagnostics, null, StandardCharsets.UTF_8)) {
            JavaCompiler.CompilationTask task = compiler.getTask(
                    null,
                    fileManager,
                    diagnostics,
                    List.of("-classpath", System.getProperty("java.class.path"),
                            "-d", classes.toString()),
                    null,
                    List.of(new SourceFile("generated.Form", source)));
            task.setProcessors(List.of(new HtmlProcessor()));

            assertTrue(task.call(), formatDiagnostics(diagnostics));
        }

        assertEquals("""
                <form action = "/users" method = "post">
                <input type = "text" name = "first" placeholder = "First &amp; Name">
                <input type = "password" name = "secret" placeholder = "">
                <input type = "submit" value = "Send">
                </form>
                """, Files.readString(classes.resolve("generated.html")));
    }

    @Test
    void privateEscaperEncodesHtmlSpecialCharacters() throws Exception {
        Method escaper = HtmlProcessor.class.getDeclaredMethod("esc", String.class);
        escaper.setAccessible(true);

        assertEquals("&amp;&quot;&lt;value&gt;", escaper.invoke(null, "&\"<value>"));
    }

    private static String formatDiagnostics(DiagnosticCollector<JavaFileObject> diagnostics) {
        return diagnostics.getDiagnostics().stream()
                .map(diagnostic -> diagnostic.getKind() + ": " + diagnostic.getMessage(null))
                .reduce("", (left, right) -> left + right + System.lineSeparator());
    }

    private static final class SourceFile extends SimpleJavaFileObject {

        private final String source;

        private SourceFile(String className, String source) {
            super(URI.create("string:///" + className.replace('.', '/') + Kind.SOURCE.extension),
                    Kind.SOURCE);
            this.source = source;
        }

        @Override
        public CharSequence getCharContent(boolean ignoreEncodingErrors) {
            return source;
        }
    }
}
