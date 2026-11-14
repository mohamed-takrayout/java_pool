package _42.spring.service.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

import _42.spring.service.repositories.UsersRepositoryJdbcImpl;
import _42.spring.service.repositories.UsersRepositoryJdbcTemplateImpl;
import _42.spring.service.services.UsersServiceImpl;

@Configuration
public class TestApplicationConfig {

    @Bean(name = "driverManagerBean")
    DataSource embeddedDatabase() {
        return new EmbeddedDatabaseBuilder()
                .setType(EmbeddedDatabaseType.HSQL)
                .addScript("classpath:schema.sql")
                .build();
    }

    @Bean(name = "usersRepositoryJdbcTemplateImpl")
    UsersRepositoryJdbcTemplateImpl usersRepositoryJdbcTemplateImpl() {
        return new UsersRepositoryJdbcTemplateImpl(embeddedDatabase());
    }

    @Bean(name = "usersRepositoryJdbcImpl")
    UsersRepositoryJdbcImpl usersRepositoryJdbcImpl() {
        return new UsersRepositoryJdbcImpl(embeddedDatabase());
    }

    @Bean(name = "usersServiceImpl")
    UsersServiceImpl usersServiceImpl() {
        return new UsersServiceImpl(usersRepositoryJdbcTemplateImpl());
    }

}
