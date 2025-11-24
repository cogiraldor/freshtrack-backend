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

import com.freshtrack.entities.Alimentos;
import com.freshtrack.entities.ListaAlimentos;
import com.freshtrack.entities.TipoAlimento;
import com.freshtrack.freshtrack.FreshtrackApplication;
import com.freshtrack.freshtrack.SqliteConfig;

public class AlimentosDao {

	private static final Logger logger = LoggerFactory.getLogger(FreshtrackApplication.class);
	SqliteConfig sqliteconfig = new SqliteConfig();

	private static final String INSERT_ALIMENTOS = "INSERT INTO alimentos (idtipoalimento, nombre, fechacaducidad, fechacompra, fecharegistro, id_usuario, valor) "
			+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

	private static final String READ_ALIMENTOS = "SELECT * from tipoalimentos";

	private static final String READ_TODOSALIMENTOS = "SELECT" + "    ta.nombre            AS tipo_alimento,"
			+ "    a.nombre             AS alimento," + "    a.fechacompra," + "    a.fechacaducidad," + "    CASE"
			+ "        WHEN DATE('now') > a.fechacaducidad THEN 'SI'" + "        ELSE 'NO'"
			+ "    END                                    AS vencido," + "    CASE"
			+ "        WHEN DATE('now') > a.fechacaducidad"
			+ "        THEN CAST(ROUND(julianday('now') - julianday(a.fechacaducidad)) AS INTEGER)" + "        ELSE 0"
			+ "    END                                    AS dias_vencido," + "    CASE"
			+ "        WHEN DATE('now') <= a.fechacaducidad"
			+ "        THEN CAST(ROUND(julianday(a.fechacaducidad) - julianday('now')+1) AS INTEGER)" + "        ELSE 0"
			+ "    END                                    AS dias_para_vencerse,"
			+ "    u.nombres || ' ' || u.apellidos        AS usuario_registro " + " FROM alimentos a "
			+ " JOIN tipoalimentos ta ON ta.id = a.idtipoalimento " + " JOIN usuarios u       ON u.id  = a.id_usuario"
			+ " WHERE u.id= ? " + " ORDER BY a.fechacaducidad";
	
	private static final String READ_ALIMENTOSPORVENCER="SELECT  ta.nombre            AS tipo_alimento,"
			+ "    a.nombre             AS alimento,"
			+ "    a.fechacompra,"
			+ "    a.fechacaducidad,"
			+ "    CAST(ROUND(julianday(a.fechacaducidad) - julianday('now'))+1 AS INTEGER) AS dias_para_vencerse,"
			+ "    u.nombres || ' ' || u.apellidos AS usuario_registro"
			+ " FROM alimentos a"
			+ " JOIN tipoalimentos ta ON ta.id = a.idtipoalimento"
			+ " JOIN usuarios u       ON u.id  = a.id_usuario"
			+ " WHERE a.fechacaducidad >= date('now')"
			+ " AND u.id=? "
			+ " ORDER BY dias_para_vencerse";

	
	/**
	 * @param alimentos
	 * @return
	 */
	public int guardarAlimentosDao(Alimentos alimentos) {

		try {
			DataSource ds = sqliteconfig.frestrackDB();
			JdbcTemplate jdbc = new JdbcTemplate(ds);

			return jdbc.update(INSERT_ALIMENTOS, alimentos.getIdtipoalimento(), alimentos.getNombre(),
					alimentos.getFechacaducidad(), alimentos.getFechacompra(), alimentos.getFecharegistro(),
					alimentos.getId_usuario(), alimentos.getValor());

		} catch (Exception e) {
			logger.error(e.getMessage());
			return 0;
		}
	}

	/**
	 * @return
	 */
	public List<TipoAlimento> listTipoAlimentoDao() {

		SqliteConfig sqliteconfig = new SqliteConfig();

		try {
			DataSource ds = sqliteconfig.frestrackDB();
			JdbcTemplate jdbc = new JdbcTemplate(ds);
			return jdbc.query(READ_ALIMENTOS, new RowMapper<TipoAlimento>() {

				// Con el mapRow, devuelve una lista TipoAlimento
				@Override
				public TipoAlimento mapRow(ResultSet rs, int rowNum) throws SQLException {
					TipoAlimento tipoalimento = new TipoAlimento();
					tipoalimento.setId(rs.getInt("id"));
					tipoalimento.setNombre(rs.getString("nombre"));
					return tipoalimento;
				}
			});

		} catch (Exception e) {
			logger.error("ERROR en Clase AlimentosDao. Metodo listTipoAlimentoDao() -- " + e.getMessage());
			return new ArrayList<>();
		}
	}

	/**
	 * @param id_usuario
	 * @return
	 */
	public List<ListaAlimentos> listaTodosAlimentosDao(String id_usuario) {

		SqliteConfig sqliteconfig = new SqliteConfig();

		try {
			DataSource ds = sqliteconfig.frestrackDB();
			JdbcTemplate jdbc = new JdbcTemplate(ds);
			return jdbc.query(READ_TODOSALIMENTOS, new RowMapper<ListaAlimentos>() {

				// Con el mapRow, devuelve una lista TipoAlimento
				@Override
				public ListaAlimentos mapRow(ResultSet rs, int rowNum) throws SQLException {
					ListaAlimentos listaAlimentos = new ListaAlimentos();
					listaAlimentos.setTipo_alimento(rs.getString("tipo_alimento"));
					listaAlimentos.setAlimento(rs.getString("alimento"));
					listaAlimentos.setFechacompra(rs.getString("fechacompra"));
					listaAlimentos.setFechacaducidad(rs.getString("fechacaducidad"));
					listaAlimentos.setVencido(rs.getString("vencido"));
					listaAlimentos.setDias_vencido(String.valueOf(rs.getInt("dias_vencido")));
					listaAlimentos.setDias_para_vencerse(String.valueOf(rs.getInt("dias_para_vencerse")));
					listaAlimentos.setUsuario_registro(rs.getString("usuario_registro"));
					return listaAlimentos;
				}
			}, id_usuario);

		} catch (Exception e) {
			logger.error("ERROR en Clase AlimentosDao. Metodo listTodosAlimentosDao(String id_usuario) -- "
					+ e.getMessage());
			return new ArrayList<>();
		}
	}
		/**
		 * @param id_usuario
		 * @return
		 */
		public List<ListaAlimentos> listaAlimentosPorVencerDao(String id_usuario) {

			SqliteConfig sqliteconfig = new SqliteConfig();

			try {
				DataSource ds = sqliteconfig.frestrackDB();
				JdbcTemplate jdbc = new JdbcTemplate(ds);
				return jdbc.query(READ_ALIMENTOSPORVENCER, new RowMapper<ListaAlimentos>() {

					// Con el mapRow, devuelve una lista TipoAlimento
					@Override
					public ListaAlimentos mapRow(ResultSet rs, int rowNum) throws SQLException {
						ListaAlimentos listaAlimentos = new ListaAlimentos();
						listaAlimentos.setTipo_alimento(rs.getString("tipo_alimento"));
						listaAlimentos.setAlimento(rs.getString("alimento"));
						listaAlimentos.setFechacompra(rs.getString("fechacompra"));
						listaAlimentos.setFechacaducidad(rs.getString("fechacaducidad"));
						listaAlimentos.setDias_para_vencerse(String.valueOf(rs.getInt("dias_para_vencerse")));
						listaAlimentos.setUsuario_registro(rs.getString("usuario_registro"));
						return listaAlimentos;
					}
				}, id_usuario);

			} catch (Exception e) {
				logger.error("ERROR en Clase AlimentosDao. Metodo listaAlimentosPorVencerDao(String id_usuario) -- "
						+ e.getMessage());
				return new ArrayList<>();
			}
		}
	}

