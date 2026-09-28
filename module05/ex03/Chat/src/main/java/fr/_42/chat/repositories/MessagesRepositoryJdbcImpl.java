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
import fr._42.chat.exceptions.NotUpdatedEntityException;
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
                if (resultSet.getTimestamp("date") != null) {
                    message.setDateTime(resultSet.getTimestamp("date").toLocalDateTime());
                } else {
                    message.setDateTime(null);
                }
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

    @Override
    public void update(Message message) throws NotUpdatedEntityException {
        try (Connection connection = dataSource.getConnection()) {
            String sql;
            sql = """
                  UPDATE
                      MESSAGES SET author=?, room=?, message=?, date=? WHERE id=?
                  """;
            PreparedStatement pst = connection.prepareStatement(sql);
            if (message.getAuthor() != null) {
                pst.setLong(1, message.getAuthor().getId());
            }
            if (message.getRoom() != null) {
                pst.setLong(2, message.getRoom().getId());
            }
            pst.setString(3, message.getText());
            if (message.getDateTime() != null) {
                pst.setTimestamp(4, Timestamp.valueOf(message.getDateTime()));
            } else {
                pst.setTimestamp(4, null);
            }
            pst.setLong(5, (long) message.getId());
            if (pst.executeUpdate() == 0) {
                throw new NotUpdatedEntityException("failed to update message with id :" + message.getId());
            }
        } catch (SQLException ex) {
            System.err.println(ex);
        }
    }
}
