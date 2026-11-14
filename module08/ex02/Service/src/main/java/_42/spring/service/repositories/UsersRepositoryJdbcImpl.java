package _42.spring.service.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import _42.spring.service.models.User;

@Component
public class UsersRepositoryJdbcImpl implements UsersRepository {

    DataSource dataSource;

    @Autowired
    public UsersRepositoryJdbcImpl(@Qualifier("driverManagerBean") DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        User user;
        String sql = "select * from users where email=?";

        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, email);
            ResultSet result = pst.executeQuery();
            if (!result.next()) {
                return Optional.empty();
            }
            user = new User();
            user.setIdentifier(result.getLong("identifier"));
            user.setEmail(email);
            return Optional.of(user);
        } catch (User.MalformedEmailException | SQLException ex) {
            System.err.println(ex.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public User findById(Long id) {
        User user;
        String sql = "select * from users where identifier=?";

        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, id);
            ResultSet result = pst.executeQuery();
            if (!result.next()) {
                return null;
            }
            user = new User();
            user.setIdentifier(id);
            user.setEmail(result.getString("email"));
            return user;
        } catch (User.MalformedEmailException | SQLException ex) {
            System.err.println(ex.getMessage());
        }
        return null;
    }

    @Override
    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        String sql = "select * from users";

        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet resultSet = pst.executeQuery();
            while (resultSet.next()) {
                User user = new User();
                user.setIdentifier(resultSet.getLong("identifier"));
                user.setEmail(resultSet.getString("email"));
                list.add(user);
            }
        } catch (SQLException | User.MalformedEmailException ex) {
            System.err.println(ex.getMessage());
            return List.of();
        }
        return list;
    }

    @Override
    public void save(User user) {
        String sql = "INSERT INTO users(email) VALUES(?)";

        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setString(1, user.getEmail());
            statement.executeUpdate();
        } catch (SQLException ex) {
            System.err.println(ex.getMessage());
        }
    }

    @Override
    public void update(User user) {
        String sql = "UPDATE users SET email=? WHERE identifier=?";

        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setString(1, user.getEmail());
            statement.setLong(2, user.getIdentifier());
            statement.executeUpdate();
        } catch (SQLException ex) {
            System.err.println(ex.getMessage());
        }
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM users WHERE identifier=?";

        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, id);
            pst.executeUpdate();
        } catch (SQLException ex) {
            System.err.println(ex.getMessage());
        }
    }

}
