package _42.spring.service.application;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import _42.spring.service.config.ApplicationConfig;
import _42.spring.service.services.UsersService;
import _42.spring.service.services.UsersServiceImpl;

public class Main {

    public static void main(String[] args) {
        try {
            ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
            UsersService usersService = context.getBean(UsersServiceImpl.class);

            System.out.println(usersService.signUp("alvares.1@mail.mail"));
        } catch (BeansException ex) {
            System.err.println(ex.getMessage());
        }

    }
}
