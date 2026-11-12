package _42.spring.service.application;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import _42.spring.service.models.User;
import _42.spring.service.repositories.UsersRepository;
import _42.spring.service.repositories.UsersRepositoryJdbcTemplateImpl;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("context.xml");
        UsersRepository usersRepository = context.getBean("usersRepositoryJdbc", UsersRepository.class);
        User user;
        try {
            user = new User(null, "alvares1@gmail.com");
            usersRepository.save(user);
            System.out.println(usersRepository.findById(1L));

            UsersRepositoryJdbcTemplateImpl template = context.getBean("usersRepositoryJdbcTemplate", UsersRepositoryJdbcTemplateImpl.class);

            template.delete(3L);
            System.out.println(template.findAll());
        } catch (User.MalformedEmailException ex) {
            System.err.println(ex.getMessage());
        }

    }
}
