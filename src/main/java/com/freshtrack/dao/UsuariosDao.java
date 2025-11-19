package com.freshtrack.dao;


import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;

import com.freshtrack.entities.Usuarios;
import com.freshtrack.freshtrack.FreshtrackApplication;
import com.freshtrack.freshtrack.SqliteConfig;

public class UsuariosDao {

	SqliteConfig sqliteconfig = new SqliteConfig();

	private static final Logger logger = LoggerFactory.getLogger(FreshtrackApplication.class);

	private static final String INSERT_USUARIOS = "INSERT INTO usuarios (id, idtipodocumento, nombres, apellidos, clave, email, direccion, celular, fecharegistro, fechamodificacion, estado) "
			+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	private static final String UPDATE_USUARIOS = "UPDATE usuarios SET nombres = ?, apellidos=? , clave=?, email=?, direccion=?, celular=?, fechamodificacion=? WHERE id = ? ";

//	private static final String READ_USUARIOS = "SELECT id, nombres, apellidos, clave, email, direccion, celular from usuarios WHERE id = ? ";
	private static final String READ_USUARIOS = "SELECT * from usuarios WHERE id = ? ";

	
	/**
	 * @param usuarios
	 * @return
	 */
	public int guardarUsuariosDao(Usuarios usuarios) {

		try {
			DataSource ds = sqliteconfig.frestrackDB();
			JdbcTemplate jdbc = new JdbcTemplate(ds);

			return jdbc.update(INSERT_USUARIOS, usuarios.getId(), usuarios.getIdtipodocumento(), usuarios.getNombres(),
					usuarios.getApellidos(), usuarios.getClave(), usuarios.getEmail(), usuarios.getDireccion(),
					usuarios.getCelular(), usuarios.getFecharegistro(), usuarios.getFechamodificacion(), 1);// Estado 1
																											// = Activo
																											// 0 =
																											// Inactivo
		} catch (Exception e) {
			logger.error("ERROR en Clase UsuariosDao. Metodo guardarUsuariosDao -- "+e.getMessage());
			return 0;
		}

	}

	/**
	 * @param usuarios
	 * @return
	 */
	public int actualizarUsuariosDao(Usuarios usuarios) {

		try {
			DataSource ds = sqliteconfig.frestrackDB();
			JdbcTemplate jdbc = new JdbcTemplate(ds);

			return jdbc.update(UPDATE_USUARIOS, usuarios.getNombres(), usuarios.getApellidos(), usuarios.getClave(),
					usuarios.getEmail(), usuarios.getDireccion(), usuarios.getCelular(),
					usuarios.getFechamodificacion(), usuarios.getId());
		} catch (Exception e) {
			logger.error("ERROR en Clase UsuariosDao. Metodo actualizarUsuariosDao -- "+e.getMessage());
			return 0;
		}

	}


	/**
	 * @param id
	 * @return
	 */
	public Usuarios consultarUsuarioByIdDao(String id) {

		try {
			DataSource ds = sqliteconfig.frestrackDB();
			JdbcTemplate jdbc = new JdbcTemplate(ds);
			return jdbc.queryForObject(READ_USUARIOS, (rs, rowNum) -> {
				Usuarios usuarios = new Usuarios();
				usuarios.setId(rs.getString("id"));
				
				// Por seguridad no traemos el tipo de documento
				//usuarios.setTipodocumento(rs.getInt("idtipodocumento"));
				usuarios.setApellidos(rs.getString("apellidos"));
				usuarios.setNombres(rs.getString("nombres"));
				usuarios.setCelular(rs.getString("celular"));
				
				// Por seguridad no mostramos la clave y la seteamos vacia
				//usuarios.setClave(rs.getString(new String()));
				
				usuarios.setDireccion(rs.getString("direccion"));
				usuarios.setEmail(rs.getString("email"));
				usuarios.setEstado(rs.getInt("estado"));
				usuarios.setFecharegistro(rs.getString("fecharegistro"));
				usuarios.setFechamodificacion(rs.getString("fechamodificacion"));
				usuarios.setLibre1(rs.getString("libre1"));
				usuarios.setLibre2(rs.getString("libre2"));
				usuarios.setLibre3(rs.getInt("libre1"));

				return usuarios;
			}, id);

		} catch (Exception e) {
			logger.error("ERROR en Clase UsuariosDao. Metodo consultarUsuariosDao -- "+e.getMessage());
			return new Usuarios();
		}

	}
}
