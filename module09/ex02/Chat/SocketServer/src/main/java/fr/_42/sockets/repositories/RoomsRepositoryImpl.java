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

import fr._42.sockets.models.Room;

@Component
public class RoomsRepositoryImpl implements CrudRepository<Room> {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public RoomsRepositoryImpl(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        initializeSchema();
    }

    @Override
    public Room findById(Long id) {
        String sql = "SELECT * FROM rooms WHERE id=?";
        try {
            return jdbcTemplate.query(sql, new RoomMapper(), id).stream().findFirst().orElse(null);
        } catch (DataAccessException e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Room> findAll() {
        List<Room> list;
        try {
            String sql = "SELECT * FROM rooms";
            list = jdbcTemplate.query(sql, new RoomMapper());
            return list;
        } catch (DataAccessException e) {
            System.err.println(e.getMessage());
        }
        return List.of();
    }

    @Override
    public void save(Room entity) {
        String sql = "INSERT INTO rooms(name) VALUES (?)";
        jdbcTemplate.update(sql, entity.getName());
    }

    @Override
    public void update(Room entity) {
        String sql = "UPDATE rooms SET name=? WHERE id=?";
        jdbcTemplate.update(sql, entity.getName(), entity.getId());
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM rooms WHERE id=?";
        jdbcTemplate.update(sql, id);
    }

    /////////////////////////////////////////////////////////
    public Room create(String name, Long userId) {
        Long roomId = jdbcTemplate.queryForObject(
                "INSERT INTO rooms(name) VALUES (?) RETURNING id",
                Long.class, name);
        join(roomId, userId);
        return new Room(roomId, name);
    }

    public Optional<Room> findLastVisitedRoom(Long userId) {
        return jdbcTemplate.query(
                "SELECT r.id, r.name FROM user_last_room l JOIN rooms r ON r.id=l.room_id WHERE l.user_id=?",
                new RoomMapper(), userId)
                .stream().findFirst();
    }

    public void join(Long roomId, Long userId) {
        String sql = "INSERT INTO room_users(room_id, user_id) VALUES (?, ?) ON CONFLICT DO NOTHING";
        jdbcTemplate.update(sql, roomId, userId);
        String sql1 = "INSERT INTO user_last_room(user_id, room_id) VALUES (?, ?)"
                + " ON CONFLICT (user_id) DO UPDATE SET room_id=EXCLUDED.room_id";
        jdbcTemplate.update(sql1, userId, roomId);
    }

    public void leave(Long roomId, Long userId) {
        jdbcTemplate.update("DELETE FROM room_users WHERE room_id=? AND user_id=?", roomId, userId);
    }

    private void initializeSchema() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS room_users ("
                + "room_id BIGINT NOT NULL REFERENCES rooms(id) ON DELETE CASCADE, "
                + "user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE, "
                + "joined_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, "
                + "PRIMARY KEY (room_id, user_id))");
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS user_last_room ("
                + "user_id BIGINT PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE, "
                + "room_id BIGINT NOT NULL REFERENCES rooms(id) ON DELETE CASCADE)");
        jdbcTemplate.execute("CREATE INDEX IF NOT EXISTS messages_room_date_idx "
                + "ON messages(room_id, date DESC, id DESC)");
    }

    static class RoomMapper implements RowMapper<Room> {

        @Override
        public Room mapRow(ResultSet rs, int rowNum) throws SQLException {
            Room room = new Room();
            room.setId(rs.getLong("id"));
            room.setName(rs.getString("name"));
            return room;
        }
    }
}
