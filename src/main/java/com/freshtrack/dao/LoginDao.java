package com.freshtrack.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.freshtrack.entities.TipoDocumento;
import com.freshtrack.freshtrack.FreshtrackApplication;
import com.freshtrack.freshtrack.SqliteConfig;

@Repository
public class LoginDao {

	private static final Logger logger = LoggerFactory.getLogger(FreshtrackApplication.class);

	private static final String READ_LOGIN = "SELECT clave FROM usuarios WHERE id = ? and estado=1";

	private static final String READ_TIPODOCUMENTO = "SELECT * FROM tipodocumento order by id";

	public String findClaveById(String id) {

		SqliteConfig sqliteconfig = new SqliteConfig();

		try {
			DataSource ds = sqliteconfig.frestrackDB();
			JdbcTemplate jdbc = new JdbcTemplate(ds);
			return jdbc.queryForObject(READ_LOGIN, String.class, id);
		} catch (Exception e) {
			logger.error("ERROR en Clase LoginDao. Metodo findClaveById(String id) -- " + e.getMessage());
			return new String();
		}
	}

	/**
	 * @return
	 */
	public List<TipoDocumento> listTipoDocumentoDao() {

		SqliteConfig sqliteconfig = new SqliteConfig();

		try {
			DataSource ds = sqliteconfig.frestrackDB();
			JdbcTemplate jdbc = new JdbcTemplate(ds);
			return jdbc.query(READ_TIPODOCUMENTO, new RowMapper<TipoDocumento>() {
				
				// Con el mapRow, devuelve una lista TipoDocumento
				@Override
				public TipoDocumento mapRow(ResultSet rs, int rowNum) throws SQLException {
					TipoDocumento tipodoc = new TipoDocumento();
					tipodoc.setId(rs.getInt("id"));
					tipodoc.setNombre(rs.getString("nombre"));
					return tipodoc;
				}
			});

		} catch (Exception e) {
			logger.error("ERROR en Clase LoginDao. Metodo listTipoDocumentoDao() -- " + e.getMessage());
			return new ArrayList<>();
		}
	}
}
