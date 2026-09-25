package fr._42.chat.repositories;

import com.zaxxer.hikari.HikariDataSource;

public class MessagesRepositoryJdbcImpl implements MessagesRepository{
	HikariDataSource dataSource;
	public MessagesRepositoryJdbcImpl(HikariDataSource dataSource){
		this.dataSource = dataSource;
	}
	@Override
	public Optional<Message> findById(Long id) {
		return null;
	}
}