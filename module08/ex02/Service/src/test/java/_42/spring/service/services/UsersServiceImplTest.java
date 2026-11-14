package _42.spring.service.services;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import _42.spring.service.config.TestApplicationConfig;

public class UsersServiceImplTest {

    ApplicationContext context;

    @BeforeEach
    void init() {
        context = new AnnotationConfigApplicationContext(TestApplicationConfig.class);
    }

    @Test
    void signUpWithUsersServiceImplTest() {
        UsersServiceImpl usersService = context.getBean(UsersServiceImpl.class);
        assertNotNull(usersService.signUp("alvares@gmail.comm"));
    }

}
