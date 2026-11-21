package fr._42.sockets.repositories;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import fr._42.sockets.models.User;

@Component
public class UsersRepositoryImpl implements UsersRepository {

    JdbcTemplate jdbcTemplate;

    @Autowired
    public UsersRepositoryImpl(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        Optional<User> user;
        String sql = "select * from users where username=?";
        try {
            user = jdbcTemplate.query(sql, new UserMapper(), username).stream().findFirst();
            return user;
        } catch (DataAccessException e) {
            System.err.println(e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public User findById(Long id) {
        User user;
        String sql = "select * from users where id=?";
        try {
            user = jdbcTemplate.query(sql, new UserMapper(), id).getFirst();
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
        String sql = "INSERT INTO users(username, password) VALUES(?,?)";
        jdbcTemplate.update(sql, user.getUsername(), user.getPassword());
    }

    @Override
    public void update(User user) {
        String sql = "UPDATE users SET username=?, password=? WHERE id=?";
        jdbcTemplate.update(sql, user.getUsername(), user.getPassword(), user.getId());
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM users WHERE id=?";
        jdbcTemplate.update(sql, id);
    }

    static class UserMapper implements RowMapper<User> {

        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setUsername(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            return user;
        }
    }
}
