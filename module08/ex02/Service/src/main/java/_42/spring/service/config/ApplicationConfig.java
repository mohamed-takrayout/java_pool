package _42.spring.service.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.zaxxer.hikari.HikariDataSource;

@Configuration
@ComponentScan("_42.spring.service")
@PropertySource("classpath:db.properties")
public class ApplicationConfig {

    @Value("${db.url}")
    private String databaseUrl;
    @Value("${db.user}")
    private String databaseUser;
    @Value("${db.password}")
    private String databasePassword;
    @Value("${db.driver.name}")
    private String databaseDriver;

    @Bean
    public DataSource driverManagerBean() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(databaseDriver);
        dataSource.setUrl(databaseUrl);
        dataSource.setUsername(databaseUser);
        dataSource.setPassword(databasePassword);
        return dataSource;
    }

    @Bean
    public DataSource hikariBean() {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setDriverClassName(databaseDriver);
        dataSource.setJdbcUrl(databaseUrl);
        dataSource.setUsername(databaseUser);
        dataSource.setPassword(databasePassword);
        return dataSource;
    }
}
