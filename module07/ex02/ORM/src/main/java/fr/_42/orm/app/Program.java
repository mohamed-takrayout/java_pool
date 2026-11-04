package fr._42.orm.app;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import fr._42.orm.logic.OrmManager;
import fr._42.orm.models.User;

public class Program {

    public static void main(String[] args) {
        try (Connection connection = DataSource.getInstance().getConnection()) {
            OrmManager manager = new OrmManager(connection, User.class);
            System.out.println("----------Add users ---------------------");
            for (int i = 1; i <= 5; i++) {
                manager.save(new User(null, "Alvares" + i, i));
            }
            System.out.println("------------fetch users -------------------");
            for (int i = 1; i <= 5; i++) {
                User u = manager.findById(Long.valueOf(i), User.class);
                printClass(u);
            }
            System.out.println("-------------upadate user 3------------------");
            User updatedUser = new User(3, "newAlavares", 11);
            manager.update(updatedUser);
            System.out.println("-------------upadate user 4------------------");
            User updatedUser1 = new User(4, null, null);
            manager.update(updatedUser1);
            System.out.println("-------------fetch users------------------");
            for (int i = 1; i < 10; i++) {
                User u = manager.findById(Long.valueOf(i), User.class);
                printClass(u);
            }
        } catch (SQLException ex) {
            System.out.println("Exception was thrown: " + ex.getMessage());
        }
    }

    private static void printClass(Object o) {
        System.out.println(o);
    }
}

class DataSource {

    private final static HikariConfig config = new HikariConfig();
    private final static HikariDataSource DATA_SOURCE;

    static {
        config.setJdbcUrl("jdbc:postgresql://localhost:5432/md07");
        config.setUsername("alvares");
        config.setPassword("alvaares");
        DATA_SOURCE = new HikariDataSource(config);
    }

    public static HikariDataSource getInstance() {
        return DATA_SOURCE;
    }
}
