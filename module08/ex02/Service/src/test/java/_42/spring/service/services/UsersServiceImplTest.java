package _42.spring.service.services;

import javax.sql.DataSource;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabase;

import _42.spring.service.config.TestApplicationConfig;
import _42.spring.service.models.User;
import _42.spring.service.repositories.UsersRepository;

public class UsersServiceImplTest {

    ApplicationContext context;
    UsersService usersService;
    UsersRepository usersRepository;

    @BeforeEach
    @SuppressWarnings("unused")
    void init() {
        context = new AnnotationConfigApplicationContext(TestApplicationConfig.class);
        usersService = (UsersService) context.getBean("usersServiceImpl");
        usersRepository = (UsersRepository) context.getBean("usersRepositoryJdbcTemplateImpl");
    }

    @AfterEach
    @SuppressWarnings("unused")
    void destroy() {
        EmbeddedDatabase embeddedDatabase = (EmbeddedDatabase) context.getBean(DataSource.class);
        embeddedDatabase.shutdown();
    }

    @Test
    void signUpWithUsersServiceImplTest() {
        String email = "alvares@gmail.comm";
        String tempPassword = usersService.signUp(email);
        assertNotNull(tempPassword);
    }

    @Test
    void signUpWithUsersServiceImplCheckingIsNewRecordAddedTest() {
        String email = "alvares@gmail.comm";
        usersService.signUp(email);
        User user = usersRepository.findByEmail(email).orElse(null);
        assertNotNull(user);
    }

}
