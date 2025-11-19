package com.freshtrack.freshtrack;

import javax.sql.DataSource;

import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.freshtrack.utilities.Constantes;

public class SqliteConfig {

	public DataSource frestrackDB() {
        
		DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName(Constantes.SQLITE.driver);
        ds.setUrl(Constantes.SQLITE.url);
        ds.setUsername(Constantes.SQLITE.user);
        ds.setPassword(Constantes.SQLITE.pass);
        return ds;
    }
}
