package fr._42.chat.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Optional;

import javax.sql.DataSource;

import fr._42.chat.exceptions.NotSavedSubEntityException;
import fr._42.chat.models.Message;
import fr._42.chat.models.Room;
import fr._42.chat.models.User;

public class MessagesRepositoryJdbcImpl implements MessagesRepository {

    private final DataSource dataSource;
    Repository<User> usersRepositoryJdbcImpl;
    Repository<Room> roomsRepositoryJdbcImpl;

    public MessagesRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
        usersRepositoryJdbcImpl = new UsersRepositoryJdbcImpl(dataSource);
        roomsRepositoryJdbcImpl = new RoomsRepositoryJdbcImpl(dataSource);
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
                Room room = roomsRepositoryJdbcImpl.findById(resultSet.getLong("room")).orElse(null);
                message.setAuthor(user);
                message.setRoom(room);
                message.setText(resultSet.getString("message"));
                message.setDateTime(resultSet.getTimestamp("date").toLocalDateTime());
            }
        } catch (SQLException ex) {
            System.err.println(ex);
        }
        return Optional.ofNullable(message);
    }

    @Override
    public void save(Message message) throws NotSavedSubEntityException {
        try (Connection connection = dataSource.getConnection()) {
            String sql = """
            INSERT INTO
                MESSAGES (author, room, message, date)
                VALUES (?,?,?,?)
            """;
            PreparedStatement pst = connection.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );
            usersRepositoryJdbcImpl.findById(message.getAuthor().getId())
                    .orElseThrow(() -> new NotSavedSubEntityException("author with provided id not found"));
            roomsRepositoryJdbcImpl.findById(message.getRoom().getId())
                    .orElseThrow(() -> new NotSavedSubEntityException("room with provided id not found"));
            pst.setLong(1, (long) message.getAuthor().getId());
            pst.setLong(2, (long) message.getRoom().getId());
            pst.setString(3, message.getText());
            pst.setTimestamp(4, Timestamp.valueOf(message.getDateTime()));
            pst.executeUpdate();

            try (ResultSet keys = pst.getGeneratedKeys()) {
                if (keys.next()) {
                    message.setId(keys.getLong(1));
                }
            }
        } catch (SQLException ex) {
            System.err.println(ex);
        }
    }
}
