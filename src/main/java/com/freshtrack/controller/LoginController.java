package com.freshtrack.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.freshtrack.entities.Login;
import com.freshtrack.entities.TipoDocumento;
import com.freshtrack.services.LoginServices;

@RestController
@CrossOrigin("*")
public class LoginController {

	/**
	 * @param login
	 * @return
	 */
	@PostMapping("/login")
	public ResponseEntity<String> loginController(@RequestBody Login login) {

		// Instanciamos el objeto de la clase services que tiene la logica
		LoginServices loginservices = new LoginServices();

		// Si es true, entonces existe el usuario y la clave es correcta
		if (loginservices.findClaveByIdServices(login)) {
			return ResponseEntity.ok("Autorizado");
		} else {
			// Retorna credencial incorrecta
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Credenciales incorrectas o usuario no existe");
		}
	}

	/**
	 * @return
	 */
	@GetMapping("/consultartipodocumentos")
	public ResponseEntity<?> listTipoDocumentoController() {

	    LoginServices loginservices = new LoginServices();
	    List<TipoDocumento> listdocumentos = loginservices.listTipoDocumentoServices();

	    if (listdocumentos.isEmpty()) {
	    	Map<String, String> mensaje = new HashMap<>();
	        mensaje.put("mensaje", "No se obtuvieron los tipos de documentos");
	        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(mensaje);
	    }
	    return ResponseEntity.ok(listdocumentos);
	}
}
