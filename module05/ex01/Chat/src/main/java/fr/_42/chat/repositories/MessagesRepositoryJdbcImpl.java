package fr._42.chat.repositories;

import com.zaxxer.hikari.HikariDataSource;
import fr._42.chat.models.Message;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class MessagesRepositoryJdbcImpl implements MessagesRepository{
	private HikariDataSource dataSource;
	public MessagesRepositoryJdbcImpl(HikariDataSource dataSource){
		this.dataSource = dataSource;
	}

	@Override
	public Optional<Message> findById(Long id) {
//		UsersRepositoriesJdbcImpl usersRepositoriesJdbc = new UsersRepositoriesJdbcImpl();
//		ChatroomRepositoriesJdbcImpl chatroomRepositoriesJdbc = new ChatroomRepositoriesJdbcImpl();
		Message message = null;
		try {
			String sql = "select * from messages where id="+id;

			PreparedStatement pst = dataSource.getConnection().prepareStatement(sql);
//			pst.setLong(1, id);
			ResultSet resultSet = pst.executeQuery();
			resultSet.next();

			message = (Message) resultSet;
//			System.out.println("result "+ message);
//			message.setMessageId(resultSet.getLong("id"));
//			message.setAuthor(usersRepositoriesJdbc.findById(resultSet.getLong("author")).get());
//			message.setRoom(chatroomRepositoriesJdbc.findById(resultSet.getLong("room")).get());
//			message.setText(resultSet.getString("message"));
//			message.setDate(resultSet.getTimestamp("date").toLocalDateTime());

		} catch (SQLException throwables) {
//			throwables.printStackTrace();
			System.err.println(""+ throwables);
		}
		return Optional.ofNullable(message);
	}
}