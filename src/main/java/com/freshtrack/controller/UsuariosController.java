package com.freshtrack.controller;

import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.freshtrack.entities.Usuarios;
import com.freshtrack.services.UsuariosServices;

@RestController
@CrossOrigin("*")
public class UsuariosController {

	/**
	 * @param usuarios
	 * @return
	 */
	@PostMapping("/crearusuario")
	public ResponseEntity<String> registrar(@RequestBody Usuarios usuarios) {

		UsuariosServices usuariosservices = new UsuariosServices();
		int filasInsertadas = usuariosservices.insertUsuariosServices(usuarios);
		if (filasInsertadas > 0) {
			return ResponseEntity.ok("Usuario y cuenta creada");
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cuenta ya existe. Usuario no registrado");
		}
	}

	/**
	 * @param id
	 * @param usuarios
	 * @return
	 */
	@PutMapping("/actualizarusuario/{id}")
	public ResponseEntity<String> actualizar(@PathVariable String id, @RequestBody Usuarios usuarios) {

		UsuariosServices usuariosservices = new UsuariosServices();

		//Se valida que la cedula no este vacia
		if (id.trim().isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
					"No se pudo procesar la identificacion del usuario. Por favor informe al Proceso de Desarrollo");
		} else {
			usuarios.setId(id); // Setemos la cedula
			int filasInsertadas = usuariosservices.actualizarUsuariosServices(usuarios);
			if (filasInsertadas > 0) {
				return ResponseEntity.ok("Datos actualizados");
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No se pudieron actualizar los datos");
			}
		}
	}
	
	/**
	 * @param id
	 * @return
	 */
	@GetMapping("/consultarusuariobyid/{id}")
	public ResponseEntity<Usuarios> consultar(@PathVariable String id) {

		UsuariosServices usuariosservices = new UsuariosServices();

		//Se valida que la cedula no este vacia
		if (id.trim().isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new Usuarios());
		} else {
			
			Usuarios usuarios=new Usuarios();
			try {
				
				//Si el objeto es nulo, lanza una exception, de lo contrario se podra usar
				usuarios =Objects.requireNonNull(usuariosservices.consultarUsuarioByIdServices(id));
				return ResponseEntity.ok(usuarios);
			} catch (Exception e) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Usuarios());
			}
			
			
		}
	}
}
