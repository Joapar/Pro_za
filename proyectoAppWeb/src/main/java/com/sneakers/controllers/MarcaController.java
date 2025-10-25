package com.sneakers.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sneakers.models.Marca;
import com.sneakers.services.MarcaService;

@RestController
@RequestMapping("/api/marcas")
@CrossOrigin(origins = "http://localhost:4200")
public class MarcaController {
	
	@Autowired
	private MarcaService servicio;
	
	@GetMapping
	public ResponseEntity<List<Marca>> listarTodos() {
        List<Marca> marcas = servicio.listarTodos();
        if (marcas.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204 No Content
        }
        return ResponseEntity.ok(marcas); // 200 OK
    }
	
	@PostMapping
	public ResponseEntity<Marca> registrar(@RequestBody Marca marca) {
        try {
            Marca nuevaMarca = servicio.agregarMarca(marca);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaMarca); // 201 Created
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // 500 Error
        }
    }
	
	@PutMapping("/{id}")
	public ResponseEntity<Marca> obtenerPorId(@PathVariable Integer id,@RequestBody Marca marca){
		Marca actualizar = servicio.obtenerPorId(id);
		actualizar.setDescripcion(marca.getDescripcion());
		if(marca == null) {
			return ResponseEntity.notFound().build();
		}else {
			try {
				Marca nuevo = servicio.actualizarMarca(actualizar);
				return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
			}catch(Exception e) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
			}
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable("id") Integer id) throws Exception{
		Marca obj = servicio.obtenerPorId(id);
		if(obj == null) {
			throw new Exception("No se encontro ID");
		}
		servicio.eliminarMarca(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@GetMapping("/{id}")
    public ResponseEntity<Marca> listarPorId(@PathVariable("id") Integer id) {
        Marca marca = servicio.obtenerPorId(id);
        if (marca == null) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
        return ResponseEntity.ok(marca); // 200 OK
    }

}
