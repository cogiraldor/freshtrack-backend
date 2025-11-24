package com.freshtrack.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.freshtrack.dao.AlimentosDao;
import com.freshtrack.entities.Alimentos;
import com.freshtrack.entities.ListaAlimentos;
import com.freshtrack.entities.TipoAlimento;
import com.freshtrack.freshtrack.FreshtrackApplication;

public class AlimentosServices {

	private static final Logger logger = LoggerFactory.getLogger(FreshtrackApplication.class);

	/**
	 * @param alimentos
	 * @return
	 */
	public int guardarAlimentosServices(Alimentos alimentos) {

		logger.info(" \n" + "Tipo: " + alimentos.getIdtipoalimento() + " \n" + "Nombre: " + alimentos.getNombre() + " \n"
				+ "Fecha caducidad: " + alimentos.getFechacaducidad() + " \n" + "Fecha compra: "
				+ alimentos.getFechacompra() + " \n" + "Fecha registro: " + alimentos.getFecharegistro() + "\n"
				+ "Id_usuario: "+alimentos.getId_usuario()+ " \n"+ "Valor: "+alimentos.getValor()+ " \n");

		AlimentosDao alimentosdao = new AlimentosDao();

		// Se envia el dato a la base de datos
		int registro = alimentosdao.guardarAlimentosDao(alimentos);
		if (registro > 0) {
			return registro;
		} else {
			return 0;
		}
	}
	
	/**
	 * @return
	 */
	public List<TipoAlimento> listTipoAlimentoServices(){
		
		AlimentosDao alimentosdao = new AlimentosDao();
		List<TipoAlimento> listalimentos = new ArrayList<>();
		
		try {
			// Si el objeto es nulo, no se usara y retornara exception
			listalimentos=Objects.requireNonNull(alimentosdao.listTipoAlimentoDao());
			return listalimentos;
		} catch (Exception e) {
			logger.error("ERROR en Clase AlimentoServices. listTipoAlimentoServices() -- " + e.getMessage());
			return new ArrayList<>();
		}
		
	}
	
/**
 * @param id_usuario
 * @return
 */
public List<ListaAlimentos> listaTodosAlimentoServices(String id_usuario){
		
		AlimentosDao alimentosdao = new AlimentosDao();
		List<ListaAlimentos> listaTodosAlimentos = new ArrayList<>();
		
		try {
			// Si el objeto es nulo, no se usara y retornara exception
			listaTodosAlimentos=Objects.requireNonNull(alimentosdao.listaTodosAlimentosDao(id_usuario));
			return listaTodosAlimentos;
		} catch (Exception e) {
			logger.error("ERROR en Clase AlimentoServices. listaTodosAlimentoServices(String id_usuario) -- " + e.getMessage());
			return new ArrayList<>();
		}
		
	}

/**
 * @param id_usuario
 * @return
 */
public List<ListaAlimentos> listaAlimentosPorVencerServices(String id_usuario){
	
	AlimentosDao alimentosdao = new AlimentosDao();
	List<ListaAlimentos> listaAlimentosPorVencer = new ArrayList<>();
	
	try {
		// Si el objeto es nulo, no se usara y retornara exception
		listaAlimentosPorVencer=Objects.requireNonNull(alimentosdao.listaAlimentosPorVencerDao(id_usuario));
		return listaAlimentosPorVencer;
	} catch (Exception e) {
		logger.error("ERROR en Clase AlimentoServices. listaAlimentosPorVencerServices(String id_usuario) -- " + e.getMessage());
		return new ArrayList<>();
	}
	
}
}
