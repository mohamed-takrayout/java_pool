package fr._42.repositories;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

import static org.junit.jupiter.api.Assertions.*;

import javax.sql.DataSource;
import java.sql.SQLException;



public class EmbeddedDataSourceTest {

	DataSource ds;

	@BeforeEach
	public void init(){
		ds = new EmbeddedDatabaseBuilder()
				.setType(EmbeddedDatabaseType.HSQL)
				.setScriptEncoding("UTF-8")
				.addScript("schema.sql")
				.addScript("data.sql")
				.build();
	}

	@Test
	@DisplayName("test get connection method retrieved with EmbeddedDataBaseBuilder against null return")
	public void testGetConnection(){
		try{
			assertNotNull(ds);
		} catch(Exception e){
			e.printStackTrace();
		}
	}


}