package fr._42.orm.logic;

import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

public final class OrmManager {

    private final Connection connection;
    private final List<Class<?>> entities;

    public OrmManager(Connection connection, Class<?>... entities) throws SQLException {
        this.connection = Objects.requireNonNull(connection);
        this.entities = List.of(entities);
        initialize();
    }

    private void initialize() throws SQLException {
        for (Class<?> type : entities) {
            String table = table(type);
            execute("DROP TABLE IF EXISTS " + id(table));
            StringJoiner columns = new StringJoiner(", ", "CREATE TABLE " + id(table) + " (", ")");
            for (Field field : mapped(type)) {
                columns.add(columnDefinition(field));
            }
            execute(columns.toString());
        }
    }

    public void save(Object entity) throws SQLException {
        Class<?> type = checked(entity);
        List<Field> fields = mapped(type);
        StringJoiner names = new StringJoiner(", ");
        StringJoiner qs = new StringJoiner(", ");
        List<Object> values = new ArrayList<>();
        for (Field f : fields) {
            if (f.isAnnotationPresent(OrmColumnId.class)) {
                continue;
            }
            names.add(id(column(f)));
            qs.add("?");
            values.add(value(f, entity));
        }
        String sql = "INSERT INTO " + id(table(type)) + " (" + names + ") VALUES (" + qs + ")";
        execute(sql, values.toArray());
    }

    public void update(Object entity) throws SQLException {
        Class<?> type = checked(entity);
        Field key = idField(type);
        Object keyValue = value(key, entity);
        if (keyValue == null) {
            throw new IllegalArgumentException("Identifier cannot be null");
        }
        StringJoiner set = new StringJoiner(", ");
        List<Object> values = new ArrayList<>();
        for (Field f : mapped(type)) {
            if (!f.equals(key)) {
                set.add(id(column(f)) + " = ?");
                values.add(value(f, entity));
            }

        }
        values.add(keyValue);
        execute("UPDATE " + id(table(type)) + " SET " + set + " WHERE " + id(column(key)) + " = ?",
                values.toArray());
    }

    public <T> T findById(Long key, Class<T> type) throws SQLException {
        Field keyField = idField(type);
        String sql = "SELECT * FROM " + id(table(type)) + " WHERE " + id(column(keyField)) + " = ?";
        System.out.println(sql.replace("?", String.valueOf(key)));
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, key);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                try {
                    T object = type.getDeclaredConstructor().newInstance();
                    for (Field f : mapped(type)) {
                        f.setAccessible(true);
                        Object raw = rs.getObject(column(f));
                        f.set(object, convertValue(raw, f.getType()));
                    }
                    return object;
                } catch (ReflectiveOperationException e) {
                    throw new SQLException("Cannot construct " + type.getName(), e);
                }
            }
        }
    }

    private void execute(String sql, Object... values) throws SQLException {
        System.out.println(sql);
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (int i = 0; i < values.length; i++) {
                ps.setObject(i + 1, values[i]);
            }
            ps.executeUpdate();
        }
    }

    private static Class<?> checked(Object o) {
        if (o == null || !o.getClass().isAnnotationPresent(OrmEntity.class)) {
            throw new IllegalArgumentException("Not an ORM entity");

        }
        return o.getClass();
    }

    private static String table(Class<?> t) {
        OrmEntity e = t.getAnnotation(OrmEntity.class);
        if (e == null) {
            throw new IllegalArgumentException("Missing @OrmEntity");

        }
        return e.table();
    }

    private static List<Field> mapped(Class<?> t) {
        List<Field> r = new ArrayList<>();
        for (Field f : t.getDeclaredFields()) {
            if (f.isAnnotationPresent(OrmColumn.class) || f.isAnnotationPresent(OrmColumnId.class)) {
                r.add(f);

            }
        }
        return r;
    }

    private static Field idField(Class<?> t) {
        return mapped(t).stream().filter(f -> f.isAnnotationPresent(OrmColumnId.class)).findFirst().orElseThrow(() -> new IllegalArgumentException("Missing identifier"));
    }

    private static String column(Field f) {
        OrmColumn c = f.getAnnotation(OrmColumn.class);
        return c == null ? f.getName() : c.name();
    }

    private static String columnDefinition(Field f) {
        if (f.isAnnotationPresent(OrmColumnId.class)) {
            return id(column(f)) + " BIGSERIAL PRIMARY KEY";

        }
        Class<?> t = f.getType();
        String sql = null;
        if (t == String.class) {
            sql = "VARCHAR(" + f.getAnnotation(OrmColumn.class).length() + ")";
        } else if (t == Integer.class || t == int.class) {
            sql = "INTEGER";
        } else if (t == Long.class || t == long.class) {
            sql = "BIGINT";
        } else if (t == Double.class || t == double.class) {
            sql = "DOUBLE PRECISION";
        } else if (t == Boolean.class || t == boolean.class) {
            sql = "BOOLEAN";
        }
        if (sql == null) {
            throw new IllegalArgumentException("Unsupported field: " + f);

        }
        return id(column(f)) + " " + sql;
    }

    private static Object value(Field f, Object o) throws SQLException {
        try {
            f.setAccessible(true);
            return f.get(o);
        } catch (IllegalAccessException e) {
            throw new SQLException(e);
        }
    }

    private static Object convertValue(Object value, Class<?> targetType) {
        if (value == null) {
            return null;
        }
        if (targetType.isInstance(value)) {
            return value;
        }
        if (value instanceof Number number) {
            if (targetType == Integer.class || targetType == int.class) {
                return number.intValue();
            }
            if (targetType == Long.class || targetType == long.class) {
                return number.longValue();
            }
            if (targetType == Double.class || targetType == double.class) {
                return number.doubleValue();
            }
            if (targetType == Float.class || targetType == float.class) {
                return number.floatValue();
            }
            if (targetType == Short.class || targetType == short.class) {
                return number.shortValue();
            }
            if (targetType == Byte.class || targetType == byte.class) {
                return number.byteValue();
            }
        }
        return value;
    }

    private static String id(String value) {
        if (!value.matches("[A-Za-z_][A-Za-z0-9_]*")) {
            throw new IllegalArgumentException("Unsafe SQL identifier: " + value);

        }
        return '"' + value + '"';
    }
}
