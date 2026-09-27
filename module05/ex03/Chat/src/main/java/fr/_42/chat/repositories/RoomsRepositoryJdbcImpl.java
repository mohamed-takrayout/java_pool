package fr._42.chat.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import javax.sql.DataSource;

import fr._42.chat.models.Room;

public class RoomsRepositoryJdbcImpl implements Repository<Room> {

    private final DataSource dataSource;

    public RoomsRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Optional<Room> findById(Long id) {
        Room room = null;
        try (Connection connection = dataSource.getConnection()) {
            String sql = "select * from rooms where id=?";
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setLong(1, id);
            ResultSet resultSet = pst.executeQuery();
            if (resultSet.next()) {
                room = new Room((Long) resultSet.getLong("id"));
                room.setName(resultSet.getString("name"));
            }
        } catch (SQLException ex) {
            System.err.println(ex);
        }
        return Optional.ofNullable(room);
    }
}
