package fr._42.chat.repositories;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DataSource {

    private final static HikariConfig config = new HikariConfig();
    private final static HikariDataSource DATA_SOURCE;

    static {
        config.setJdbcUrl("jdbc:postgresql://localhost:5432/chat");
        config.setUsername("alvares");
        config.setPassword("alvaares");
        DATA_SOURCE = new HikariDataSource(config);
    }

    public static HikariDataSource getInstance() {
        return DATA_SOURCE;
    }
}
