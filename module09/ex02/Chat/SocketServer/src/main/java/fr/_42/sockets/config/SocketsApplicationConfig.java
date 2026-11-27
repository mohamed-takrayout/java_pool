package fr._42.sockets.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.zaxxer.hikari.HikariDataSource;

@Configuration
@ComponentScan("fr._42.sockets")
@PropertySource("classpath:db.properties")
public class SocketsApplicationConfig {

    @Value("${db.url}")
    private String databaseUrl;
    @Value("${db.user}")
    private String databaseUser;
    @Value("${db.password}")
    private String databasePassword;
    @Value("${db.driver.name}")
    private String databaseDriver;

    @Bean
    public DataSource hikariBean() {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setDriverClassName(databaseDriver);
        dataSource.setJdbcUrl(databaseUrl);
        dataSource.setUsername(databaseUser);
        dataSource.setPassword(databasePassword);
        return dataSource;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }
}
