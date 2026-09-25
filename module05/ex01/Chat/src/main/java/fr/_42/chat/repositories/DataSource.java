package fr._42.chat.repositories;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DataSource {
	private static HikariConfig config = new HikariConfig();
	private static HikariDataSource ds;

	static {
		config.setJdbcUrl( "url_to_postgresql");
		config.setUsername( "" );
		config.setPassword( "" );
//		config.addDataSourceProperty( "cachePrepStmts" , "true" );
//		config.addDataSourceProperty( "prepStmtCacheSize" , "250" );
//		config.addDataSourceProperty( "prepStmtCacheSqlLimit" , "2048" );
		ds = new HikariDataSource( config );
	}

	public static Connection getConnection() throws SQLException {
		return ds.getConnection();
	}

	public static HikariDataSource getInstance(){
		return ds;
	}

}