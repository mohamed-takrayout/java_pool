package fr._42.orm.logic;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class OrmManagerTest {

    @OrmEntity(table = "users")
    static class User {

        @OrmColumnId
        private Long id;
        @OrmColumn(name = "name", length = 20)
        private String name;
        @OrmColumn(name = "age")
        private Integer age;

        User() {
        }

        User(Long id, String name, Integer age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
    }

    @OrmEntity(table = "users_int_id")
    static class UserIntId {

        @OrmColumnId
        private Integer id;
        @OrmColumn(name = "name", length = 20)
        private String name;

        UserIntId() {
        }

        UserIntId(Integer id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    private Connection connection() throws Exception {
        return DriverManager.getConnection("jdbc:h2:mem:" + System.nanoTime());
    }

    @Test
    void initializesSchemaAndSavesNonIdentifierFields() throws Exception {
        try (Connection connection = connection()) {
            OrmManager manager = new OrmManager(connection, User.class);
            manager.save(new User(null, "Alvares", 42));

            ResultSet result = connection.createStatement().executeQuery("SELECT \"name\", \"age\" FROM \"users\"");
            assertTrue(result.next());
            assertEquals("Alvares", result.getString("name"));
            assertEquals(42, result.getInt("age"));
        }
    }

    @Test
    void updateBindsNullValues() throws Exception {
        try (Connection connection = connection()) {
            OrmManager manager = new OrmManager(connection, User.class);
            manager.save(new User(null, "Alvares", 42));
            ResultSet keys = connection.createStatement().executeQuery("SELECT \"id\" FROM \"users\"");
            assertTrue(keys.next());
            long id = keys.getLong(1);

            manager.update(new User(id, null, null));

            ResultSet result = connection.createStatement().executeQuery("SELECT \"name\", \"age\" FROM \"users\"");
            assertTrue(result.next());
            assertNull(result.getString("name"));
            assertNull(result.getObject("age"));
        }
    }

    @Test
    void findsAndHydratesAnEntity() throws Exception {
        try (Connection connection = connection()) {
            OrmManager manager = new OrmManager(connection, User.class);
            manager.save(new User(null, "Moha", 33));
            ResultSet keys = connection.createStatement().executeQuery("SELECT \"id\" FROM \"users\"");
            assertTrue(keys.next());
            long id = keys.getLong(1);

            User found = manager.findById(id, User.class);

            assertNotNull(found);
            assertEquals(id, found.id);
            assertEquals("Moha", found.name);
            assertEquals(33, found.age);
        }
    }

    @Test
    void findsAndHydratesIntegerIdentifierEntity() throws Exception {
        try (Connection connection = connection()) {
            OrmManager manager = new OrmManager(connection, UserIntId.class);
            manager.save(new UserIntId(null, "Moha"));
            ResultSet keys = connection.createStatement().executeQuery("SELECT \"id\" FROM \"users_int_id\"");
            assertTrue(keys.next());
            long id = keys.getLong(1);

            UserIntId found = manager.findById(id, UserIntId.class);

            assertNotNull(found);
            assertEquals((int) id, found.id);
            assertEquals("Moha", found.name);
        }
    }

    @Test
    void rejectsUpdateWithoutIdentifier() throws Exception {
        try (Connection connection = connection()) {
            OrmManager manager = new OrmManager(connection, User.class);
            assertThrows(IllegalArgumentException.class,
                    () -> manager.update(new User(null, "No id", 1)));
        }
    }

    @Test
    void invokesPrivateMetadataHelpersThroughReflection() throws Exception {
        assertEquals(User.class, invokeStatic("checked", new Class<?>[]{Object.class}, new User()));
        assertEquals("users", invokeStatic("table", new Class<?>[]{Class.class}, User.class));
        assertEquals(3, ((List<?>) invokeStatic("mapped", new Class<?>[]{Class.class}, User.class)).size());
        assertEquals("id", ((java.lang.reflect.Field) invokeStatic(
                "idField", new Class<?>[]{Class.class}, User.class)).getName());

        Field nameField = User.class.getDeclaredField("name");
        assertEquals("name", invokeStatic("column", new Class<?>[]{java.lang.reflect.Field.class}, nameField));
        assertEquals("\"name\" VARCHAR(20)", invokeStatic(
                "columnDefinition", new Class<?>[]{java.lang.reflect.Field.class}, nameField));
        assertEquals("\"id\" BIGSERIAL PRIMARY KEY", invokeStatic(
                "columnDefinition", new Class<?>[]{java.lang.reflect.Field.class},
                User.class.getDeclaredField("id")));
        assertEquals("Alvares", invokeStatic("value",
                new Class<?>[]{java.lang.reflect.Field.class, Object.class}, nameField,
                new User(1L, "Alvares", 20)));
        assertEquals("\"users\"", invokeStatic("id", new Class<?>[]{String.class}, "users"));
    }

    @Test
    void privateHelpersRejectInvalidInput() throws Exception {
        Object notEntity = new Object();
        assertInvocationCause(IllegalArgumentException.class, "checked",
                new Class<?>[]{Object.class}, notEntity);
        assertInvocationCause(IllegalArgumentException.class, "table",
                new Class<?>[]{Class.class}, Object.class);
        assertInvocationCause(IllegalArgumentException.class, "id",
                new Class<?>[]{String.class}, "users; DROP TABLE users");

        class NoId {
        }
        assertInvocationCause(IllegalArgumentException.class, "idField",
                new Class<?>[]{Class.class}, NoId.class);
    }

    @Test
    void invokesPrivateExecuteAndBindsAllParameters() throws Exception {
        try (Connection connection = connection()) {
            OrmManager manager = new OrmManager(connection, User.class);
            Method execute = OrmManager.class.getDeclaredMethod("execute", String.class, Object[].class);
            execute.setAccessible(true);
            execute.invoke(manager, "CREATE TABLE \"private_table\" (\"value\" INTEGER)", new Object[0]);
            execute.invoke(manager, "INSERT INTO \"private_table\" (\"value\") VALUES (?)",
                    new Object[]{42});

            ResultSet result = connection.createStatement().executeQuery(
                    "SELECT \"value\" FROM \"private_table\"");
            assertTrue(result.next());
            assertEquals(42, result.getInt(1));
        }
    }

    private static Object invokeStatic(String name, Class<?>[] parameterTypes, Object... arguments)
            throws Exception {
        Method method = OrmManager.class.getDeclaredMethod(name, parameterTypes);
        method.setAccessible(true);
        return method.invoke(null, arguments);
    }

    private static void assertInvocationCause(Class<? extends Throwable> expected, String name,
            Class<?>[] parameterTypes, Object... arguments) {
        InvocationTargetException exception = assertThrows(InvocationTargetException.class,
                () -> invokeStatic(name, parameterTypes, arguments));
        assertInstanceOf(expected, exception.getCause());
    }
}
