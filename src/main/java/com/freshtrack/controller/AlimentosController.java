package com.freshtrack.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.freshtrack.entities.Alimentos;
import com.freshtrack.entities.ListaAlimentos;
import com.freshtrack.entities.TipoAlimento;
import com.freshtrack.services.AlimentosServices;

@RestController
@CrossOrigin("*")
public class AlimentosController {

	/**
	 * @param alimentos
	 * @return
	 */
	@PostMapping("/registroalimentos")
    public ResponseEntity<String> registrar(@RequestBody Alimentos alimentos) {
		
		AlimentosServices alimentosservices=new AlimentosServices();
        int filasInsertadas = alimentosservices.guardarAlimentosServices(alimentos);
        if (filasInsertadas > 0) {
            return ResponseEntity.ok("Alimento registrado");
        }
        return ResponseEntity.status(HttpStatus.CONFLICT)
                             .body("Alimento no registrado");
    }
	
	
	/**
	 * @return
	 */
	@GetMapping("/consultartipoalimentos")
	public ResponseEntity<List<TipoAlimento>> listTipoDocumentoController() {

		AlimentosServices alimentosservices = new AlimentosServices();
	    List<TipoAlimento> listalimentos = alimentosservices.listTipoAlimentoServices();

	    if (listalimentos.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ArrayList<>());
	    }
	    return ResponseEntity.ok(listalimentos);
	}
	
	/**
	 * @param id
	 * @return
	 */
	@GetMapping("/consultartodosalimentos/{id}")
	public ResponseEntity<List<ListaAlimentos>> listaTodosAlimentosController(@PathVariable String id) {

		AlimentosServices alimentosservices = new AlimentosServices();
	    List<ListaAlimentos> listaTodosAlimentos = alimentosservices.listaTodosAlimentoServices(id);

	    if (listaTodosAlimentos.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ArrayList<>());
	    }
	    return ResponseEntity.ok(listaTodosAlimentos);
	}
	
	/**
	 * @param id
	 * @return
	 */
	@GetMapping("/consultaralimentosporvencer/{id}")
	public ResponseEntity<List<ListaAlimentos>> listaAlimentosPorVencerController(@PathVariable String id) {

		AlimentosServices alimentosservices = new AlimentosServices();
	    List<ListaAlimentos> listaAlimentosPorVencer = alimentosservices.listaAlimentosPorVencerServices(id);

	    if (listaAlimentosPorVencer.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ArrayList<>());
	    }
	    return ResponseEntity.ok(listaAlimentosPorVencer);
	}
}
