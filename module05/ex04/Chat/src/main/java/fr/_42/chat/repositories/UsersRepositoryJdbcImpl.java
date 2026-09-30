package fr._42.chat.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import fr._42.chat.models.Room;
import fr._42.chat.models.User;

public class UsersRepositoryJdbcImpl implements UsersRepository {

    private final DataSource dataSource;
    private final ObjectMapper objectMapper;

    public UsersRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
        this.objectMapper = new ObjectMapper();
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

    private List<Room> parseRooms(String json) {
        try {
            return objectMapper.readValue(json, new TypeReference<List<Room>>() {
            });
        } catch (Exception exception) {
        }
        return null;
    }

    @Override
    public List<User> findAll(int page, int size) {
        List<User> users = new ArrayList<>();
        try (Connection connection = dataSource.getConnection()) {
            String sql = """
                WITH page_users AS (
                    SELECT u.id, u.login, u.password
                    FROM users u
                    ORDER BY u.id
                    LIMIT ?
                    OFFSET ?
                ),
                owned_rooms AS (
                    SELECT r.owner AS user_id,
                        jsonb_agg(
                            jsonb_build_object('id', r.id, 'owner', r.owner, 'name', r.name)
                            ORDER BY r.id
                        ) AS rooms
                    FROM rooms r
                    JOIN page_users u ON u.id = r.owner
                    GROUP BY r.owner
                ),
                participated_rooms AS (
                    SELECT x.user_id, jsonb_agg(
                            jsonb_build_object('id', x.room_id, 'owner', x.owner, 'name', x.name)
                            ORDER BY x.room_id
                        ) AS rooms
                    FROM (
                        SELECT DISTINCT m.author AS user_id, r.id AS room_id, r.owner, r.name
                        FROM messages m
                        JOIN rooms r ON r.id = m.room
                        JOIN page_users u ON u.id = m.author
                    ) x
                    GROUP BY x.user_id
                )
                SELECT u.id, u.login, u.password,
                    COALESCE(o.rooms, '[]'::jsonb) AS owned_rooms,
                    COALESCE(p.rooms, '[]'::jsonb) AS participated_rooms
                FROM page_users u
                LEFT JOIN owned_rooms o ON o.user_id = u.id
                LEFT JOIN participated_rooms p ON p.user_id = u.id
                ORDER BY u.id
            """;
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setLong(1, size);
            pst.setLong(2, size * page);
            ResultSet resultSet = pst.executeQuery();
            Long id;
            String login;
            String password;
            while (resultSet.next()) {
                id = resultSet.getLong("id");
                User user = new User(id);
                login = resultSet.getString("login");
                user.setLogin(login);
                password = resultSet.getString("password");
                user.setPassword(password);
                List<Room> userRooms = parseRooms(resultSet.getString("owned_rooms"));
                user.setRooms(userRooms);
                List<Room> participated_rooms = parseRooms(resultSet.getString("participated_rooms"));
                user.setAllRooms(participated_rooms);
                users.add(user);
            }
        } catch (SQLException ex) {
            System.err.println(ex);
        }
        return users;
    }
}
