package com.freshtrack.services;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.freshtrack.dao.UsuariosDao;
import com.freshtrack.entities.Usuarios;
import com.freshtrack.freshtrack.FreshtrackApplication;

public class UsuariosServices {

	private static final Logger logger = LoggerFactory.getLogger(FreshtrackApplication.class);

	public int insertUsuariosServices(Usuarios usuarios) {

		logger.info(" \n" + "Cedula: " + usuarios.getId() + " \n" + "Tipo documento: " + usuarios.getIdtipodocumento()
				+ "\n " + "Nombres: " + usuarios.getNombres() + " \n" + "Apellidos: " + usuarios.getApellidos() + " \n"
				+ "Clave: " + usuarios.getClave() + " \n" + "Email: " + usuarios.getEmail() + "\n" + "Direccion: "
				+ usuarios.getDireccion() + "\n" + "Celular: " + usuarios.getCelular() + "\n" + "Fecha registro: "
				+ usuarios.getFecharegistro()+ "\n" + "Fecha modificacion: "+usuarios.getFechamodificacion() + "\n");

		UsuariosDao usuariosdao = new UsuariosDao();

		// Se envian los datos a la base de datos
		int registro = usuariosdao.guardarUsuariosDao(usuarios);
		if (registro > 0) {
			return registro;
		} else {
			return 0;
		}
	}
	
	public int actualizarUsuariosServices(Usuarios usuarios) {

		logger.info(" \n" + "Cedula: " + usuarios.getId() + " \n" + "Tipo documento: " + usuarios.getIdtipodocumento()
				+ "\n " + "Nombres: " + usuarios.getNombres() + " \n" + "Apellidos: " + usuarios.getApellidos() + " \n"
				+ "Clave: " + usuarios.getClave() + " \n" + "Email: " + usuarios.getEmail() + "\n" + "Direccion: "
				+ usuarios.getDireccion() + "\n" + "Celular: " + usuarios.getCelular() + "\n" + "Fecha registro: "
				+  "\n" + "Fecha modificacion: "+usuarios.getFechamodificacion() + "\n");

		UsuariosDao usuariosdao = new UsuariosDao();

		// Se envian los datos a la base de datos
		int registro = usuariosdao.actualizarUsuariosDao(usuarios);
		if (registro > 0) {
			return registro;
		} else {
			return 0;
		}
	}
	
	
	public Usuarios consultarUsuarioByIdServices(String id){
		
		Usuarios usuariosservices = new Usuarios();
		UsuariosDao usuariosdao = new UsuariosDao();
		
		try {
			// Si el objeto es nulo, no se usara y retornara exception
			usuariosservices=Objects.requireNonNull(usuariosdao.consultarUsuarioByIdDao(id));
			return usuariosservices;
		} catch (Exception e) {
			logger.error("ERROR en Clase UsuariosServices. Metodo consultarUsuarioByIdServices(String id) -- " + e.getMessage());
			return new Usuarios();
		}
		
	}
}
