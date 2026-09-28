package fr._42.chat.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import fr._42.chat.models.User;

public class UsersRepositoryJdbcImpl implements UsersRepository {

    private final DataSource dataSource;

    public UsersRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Optional<User> findById(Long id) {
        User user = null;
        try (Connection connection = dataSource.getConnection()) {
            String sql = "select * from users where id=?";
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setLong(1, id);
            ResultSet resultSet = pst.executeQuery();
            if (resultSet.next()) {
                user = new User((Long) resultSet.getLong("id"));
                user.setLogin(resultSet.getString("login"));
                user.setPassword(resultSet.getString("password"));
            }
        } catch (SQLException ex) {
            System.err.println(ex);
        }
        return Optional.ofNullable(user);
    }

    @Override
    public List<User> findAll(int page, int size) {
        List<User> users = new ArrayList<>();
        try (Connection connection = dataSource.getConnection()) {
            String sql = """
                WITH page_users AS (
                    SELECT *
                    FROM users LIMIT ? OFFSET ?
                ),
                owned_rooms AS (
                    SELECT * FROM rooms JOIN page_users ON page_users.id = rooms.owner
                )
                SELECT * FROM owned_rooms ;
            """;
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setLong(1, size);
            pst.setLong(2, size * page);
            ResultSet resultSet = pst.executeQuery();
            Long id;
            String login;
            String password;
            while (resultSet.next()) {
                // System.out.println(resultSet.getBlob("name"));
                id = resultSet.getLong("id");
                login = resultSet.getString("login");
                password = resultSet.getString("password");
                users.add(new User(id, login, password, null, null));
            }
        } catch (SQLException ex) {
            System.err.println(ex);
        }
        return users;
    }
}
