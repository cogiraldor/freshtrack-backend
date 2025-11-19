package com.freshtrack.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.freshtrack.dao.LoginDao;
import com.freshtrack.entities.Login;
import com.freshtrack.entities.TipoDocumento;
import com.freshtrack.freshtrack.FreshtrackApplication;



public class LoginServices {

	private static final Logger logger = LoggerFactory.getLogger(FreshtrackApplication.class);
	
	/**
	 * @param login
	 * @return
	 */
	public boolean findClaveByIdServices(Login login) {
		
		logger.info("Cedula: "+login.getId() + "   Clave: "+ login.getClave());
		
		LoginDao logindao=new LoginDao();

		// Se realiza la busqueda de la clave en base de datos
		String clave = logindao.findClaveById(login.getId());
		
		//Se valida a traves de comparacion si la clave es correcta
		if (clave.equals(login.getClave())) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * @return
	 */
	public List<TipoDocumento> listTipoDocumentoServices(){
		
		LoginDao logindao=new LoginDao();
		List<TipoDocumento> listdocumentos = new ArrayList<>();
		
		try {
			// Si el objeto es nulo, no se usara y retornara exception
			listdocumentos=Objects.requireNonNull(logindao.listTipoDocumentoDao());
			return listdocumentos;
		} catch (Exception e) {
			logger.error("ERROR en Clase LoginServices. listTipoDocumentoServices() -- " + e.getMessage());
			return new ArrayList<>();
		}
		
	}
}
