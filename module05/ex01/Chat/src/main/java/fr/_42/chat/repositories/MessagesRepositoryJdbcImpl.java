package fr._42.chat.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import javax.sql.DataSource;

import fr._42.chat.models.Chatroom;
import fr._42.chat.models.Message;
import fr._42.chat.models.User;

public class MessagesRepositoryJdbcImpl implements MessagesRepository {

    private final DataSource dataSource;
    Repository<User> usersRepositoryJdbcImpl;
    Repository<Chatroom> roomsRepositoryJdbcImpl;

    public MessagesRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
        usersRepositoryJdbcImpl = new UsersRepositoryJdbcImpl(dataSource);
        roomsRepositoryJdbcImpl = new ChatroomsRepositoryJdbcImpl(dataSource);
    }

    @Override
    public Optional<Message> findById(Long id) {
        Message message = null;
        try (Connection connection = dataSource.getConnection()) {
            String sql = "select * from messages where id=?";
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setLong(1, id);
            ResultSet resultSet = pst.executeQuery();
            if (resultSet.next()) {
                message = new Message(id);
                User user = usersRepositoryJdbcImpl.findById(resultSet.getLong("author")).orElse(null);
                Chatroom room = roomsRepositoryJdbcImpl.findById(resultSet.getLong("room")).orElse(null);
                message.setAuthor(user);
                message.setRoom(room);
                message.setText(resultSet.getString("message"));
                message.setDate(resultSet.getTimestamp("date").toLocalDateTime());
            }
        } catch (SQLException ex) {
            System.err.println(ex);
        }
        return Optional.ofNullable(message);
    }
}
