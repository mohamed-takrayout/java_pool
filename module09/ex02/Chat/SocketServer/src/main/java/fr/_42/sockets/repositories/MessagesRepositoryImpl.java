package fr._42.sockets.repositories;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import fr._42.sockets.models.Message;

@Component
public class MessagesRepositoryImpl implements CrudRepository<Message> {

    JdbcTemplate jdbcTemplate;

    @Autowired
    public MessagesRepositoryImpl(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Message findById(Long id) {
        String sql = "select * from messages where id=?";
        try {
            return jdbcTemplate.query(sql, new MessageMapper(), id).stream().findFirst().orElse(null);
        } catch (DataAccessException e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Message> findAll() {
        List<Message> list;
        String sql = "select * from messages";
        try {
            list = jdbcTemplate.query(sql, new MessageMapper());
            return list;
        } catch (DataAccessException e) {
            System.err.println(e.getMessage());
        }
        return List.of();
    }

    @Override
    public void save(Message msg) {
        String sql = "INSERT INTO messages(sender, text) VALUES(?,?)";
        jdbcTemplate.update(sql, msg.getSender(), msg.getText());
    }

    @Override
    public void update(Message msg) {
        String sql = "UPDATE messages SET sender=?, text=? WHERE id=?";
        jdbcTemplate.update(sql, msg.getSender(), msg.getText(), msg.getId());
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM messages WHERE id=?";
        jdbcTemplate.update(sql, id);
    }

    static class MessageMapper implements RowMapper<Message> {

        @Override
        public Message mapRow(ResultSet rs, int rowNum) throws SQLException {
            Message msg = new Message();
            msg.setId(rs.getLong("id"));
            msg.setSender(rs.getLong("sender"));
            msg.setText(rs.getString("text"));
            msg.setDate(rs.getTimestamp("date").toLocalDateTime());
            return msg;
        }
    }
}
