package _42.spring.service.repositories;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import _42.spring.service.models.User;

@Component
public class UsersRepositoryJdbcTemplateImpl implements UsersRepository {

    JdbcTemplate jdbcTemplate;

    @Autowired
    public UsersRepositoryJdbcTemplateImpl(@Qualifier("driverManagerBean") DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        Optional<User> user;
        String sql = "select * from users where email=?";
        Object[] queriesData = new Object[]{email};
        try {
            user = jdbcTemplate.query(sql, queriesData, new UserMapper()).stream().findFirst();
            return user;
        } catch (DataAccessException e) {
            System.err.println(e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public User findById(Long id) {
        User user;
        String sql = "select * from users where identifier=?";
        Object[] queriesData = new Object[]{id};
        try {
            user = jdbcTemplate.query(sql, queriesData, new UserMapper()).getFirst();
            return user;
        } catch (DataAccessException e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<User> findAll() {
        List<User> list;
        String sql = "select * from users";
        try {
            list = jdbcTemplate.query(sql, new UserMapper());
            return list;
        } catch (DataAccessException e) {
            System.err.println(e.getMessage());
        }
        return List.of();
    }

    @Override
    public void save(User user) {
        String sql = "INSERT INTO users(email) VALUES(?)";
        jdbcTemplate.update(sql, user.getEmail());
    }

    @Override
    public void update(User user) {
        String sql = "UPDATE users SET email=? WHERE identifier=?";
        jdbcTemplate.update(sql, user.getEmail(), user.getIdentifier());
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM users WHERE identifier=?";
        jdbcTemplate.update(sql, id);
    }

    static class UserMapper implements RowMapper<User> {

        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
            user.setIdentifier(rs.getLong("identifier"));
            try {
                user.setEmail(rs.getString("email"));
            } catch (User.MalformedEmailException ex) {
            }
            return user;
        }
    }
}
