package fr._42.reflection.app;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import fr._42.reflection.classes.Car;
import fr._42.reflection.classes.User;

class ReflectionTest {

    @Test
    void classesExposeExpectedFieldsConstructorsAndPublicMethods() {
        assertEquals(
                Arrays.asList("firstName", "lastName", "height"),
                Arrays.stream(User.class.getDeclaredFields()).map(Field::getName).toList());
        assertEquals(
                Arrays.asList("model", "price", "electric"),
                Arrays.stream(Car.class.getDeclaredFields()).map(Field::getName).toList());
        assertEquals(2, User.class.getConstructors().length);
        assertEquals(2, Car.class.getConstructors().length);
        assertTrue(Arrays.stream(User.class.getDeclaredMethods())
                .anyMatch(method -> Modifier.isPublic(method.getModifiers())
                        && method.getName().equals("grow")));
        assertTrue(Arrays.stream(Car.class.getDeclaredMethods())
                .anyMatch(method -> Modifier.isPublic(method.getModifiers())
                        && method.getName().equals("discount")));
    }

    @Test
    void privateFieldsAndPublicMethodsCanBeUsedReflectively() throws ReflectiveOperationException {
        Constructor<User> constructor = User.class.getConstructor(String.class, String.class, int.class);
        User user = constructor.newInstance("Grace", "Hopper", 160);

        Field height = User.class.getDeclaredField("height");
        height.setAccessible(true);
        height.set(user, 170);
        Method grow = User.class.getMethod("grow", int.class);

        assertEquals(175, grow.invoke(user, 5));
        assertEquals(175, height.get(user));
    }

    @Test
    void privateParserConvertsSupportedTypes() throws Exception {
        Method parse = Program.class.getDeclaredMethod("parse", String.class, Class.class);
        parse.setAccessible(true);

        assertEquals("text", parse.invoke(null, "text", String.class));
        assertEquals(42, parse.invoke(null, "42", int.class));
        assertEquals(42, parse.invoke(null, "42", Integer.class));
        assertEquals(4.5, parse.invoke(null, "4.5", double.class));
        assertEquals(true, parse.invoke(null, "true", Boolean.class));
        assertEquals(9L, parse.invoke(null, "9", long.class));
    }

    @Test
    void privateParserRejectsUnsupportedTypes() throws Exception {
        Method parse = Program.class.getDeclaredMethod("parse", String.class, Class.class);
        parse.setAccessible(true);

        InvocationTargetException exception = assertThrows(InvocationTargetException.class,
                () -> parse.invoke(null, "value", Object.class));
        assertTrue(exception.getCause() instanceof IllegalArgumentException);
    }

    @Test
    void privateProgramConstructorCanBeInvokedReflectively() throws Exception {
        Constructor<Program> constructor = Program.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        assertTrue(constructor.newInstance() instanceof Program);
    }
}
