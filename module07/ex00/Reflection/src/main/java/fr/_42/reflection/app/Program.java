package fr._42.reflection.app;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class Program {

    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        Set<Class<?>> classes;
        System.out.println("Classes:");
        String packageName = "fr._42.reflection.classes";
        try (INPUT) {
            classes = getClassesInPackage(packageName);
            classes.forEach(c -> System.out.println(c.getSimpleName()));
            System.out.println("---------------------\nEnter class name:");
            String name = INPUT.nextLine().trim();
            Class<?> type = classes.stream().filter(c -> c.getSimpleName().equals(name)).findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Unknown class: " + name));
            try {
                run(type);
            } catch (ReflectiveOperationException | RuntimeException e) {
                System.err.println("Operation failed: " + e.getMessage());
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(Program.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public static Set<Class<?>> getClassesInPackage(String packageName) throws IOException, ClassNotFoundException {
        Set<Class<?>> classes = new HashSet<>();
        String packagePath = packageName.replace('.', '/');
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        Enumeration<URL> resources = classLoader.getResources(packagePath);

        while (resources.hasMoreElements()) {
            URL resource = resources.nextElement();
            String protocol = resource.getProtocol();
            if (!"jar".equals(protocol)) {
                continue;
            }
            String resourcePath = resource.getPath();
            String jarPath = resourcePath.substring("file:".length(), resource.getPath().indexOf("!"));
            jarPath = URLDecoder.decode(jarPath, StandardCharsets.UTF_8);
            try (JarFile jar = new JarFile(jarPath)) {
                Enumeration<JarEntry> entries = jar.entries();
                while (entries.hasMoreElements()) {
                    JarEntry entry = entries.nextElement();
                    String entryName = entry.getName();
                    if (entryName.startsWith(packagePath) && entryName.endsWith(".class") && !entry.isDirectory()) {
                        String className = entryName.replace('/', '.').substring(0, entryName.length() - ".class".length());
                        classes.add(Class.forName(className));
                    }
                }
            }
        }
        return classes;
    }

    private static void run(Class<?> type) throws ReflectiveOperationException {
        System.out.println("---------------------\nfields:");
        for (Field f : type.getDeclaredFields()) {
            System.out.printf("    %s %s%n", f.getType().getSimpleName(), f.getName());
        }
        System.out.println("methods:");
        for (Method m : type.getDeclaredMethods()) {
            if (Modifier.isPublic(m.getModifiers())) {
                System.out.printf("    %s %s(%s)%n", m.getReturnType().getSimpleName(), m.getName(),
                        Arrays.stream(m.getParameterTypes()).map(Class::getSimpleName).reduce((a, b) -> a + "," + b).orElse(""));
            }
        }
        System.out.println("---------------------\nLet's create an object.");
        Object[] values = new Object[type.getDeclaredFields().length];
        for (int i = 0; i < values.length; i++) {
            Field f = type.getDeclaredFields()[i];
            System.out.println(f.getName() + ":");
            values[i] = parse(INPUT.nextLine().trim(), f.getType());
        }
        Constructor<?> ctor = Arrays.stream(type.getConstructors()).filter(c -> c.getParameterCount() == values.length)
                .findFirst().orElseThrow();
        Object object = ctor.newInstance(values);
        System.out.println("Object created: " + object);
        System.out.println("---------------------\nEnter name of the field for changing:");
        Field field = type.getDeclaredField(INPUT.nextLine().trim());
        field.setAccessible(true);
        System.out.println("Enter " + field.getType().getSimpleName() + " value:");
        field.set(object, parse(INPUT.nextLine().trim(), field.getType()));
        System.out.println("Object updated: " + object);
        System.out.println("---------------------\nEnter name of the method for call:");
        String methodName = INPUT.nextLine().trim().split("\\(")[0];
        Method method = Arrays.stream(type.getMethods()).filter(m -> m.getName().equals(methodName)).findFirst().orElseThrow();
        Object[] arguments = new Object[method.getParameterCount()];
        for (int i = 0; i < arguments.length; i++) {
            System.out.println("Enter " + method.getParameterTypes()[i].getSimpleName() + " value:");
            arguments[i] = parse(INPUT.nextLine().trim(), method.getParameterTypes()[i]);
        }
        Object result = method.invoke(object, arguments);
        if (method.getReturnType() != void.class) {
            System.out.println("Method returned:\n" + result);
        }
    }

    private static Object parse(String value, Class<?> type) {
        if (type == String.class) {
            return value;
        }
        if (type == int.class || type == Integer.class) {
            return Integer.valueOf(value);
        }
        if (type == double.class || type == Double.class) {
            return Double.valueOf(value);
        }
        if (type == boolean.class || type == Boolean.class) {
            return Boolean.valueOf(value);
        }
        if (type == long.class || type == Long.class) {
            return Long.valueOf(value);
        }
        throw new IllegalArgumentException("Unsupported type: " + type);
    }
}
