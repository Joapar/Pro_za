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

import com.sneakers.models.Producto;
import com.sneakers.services.ProductoService;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductoController {
	
	@Autowired
	private ProductoService servicio;
	
	@GetMapping
	public ResponseEntity<List<Producto>> listarTodos(){
		List<Producto> productos = servicio.listarTodos();
		if(productos.isEmpty()) {
			return ResponseEntity.noContent().build(); //204 no content
		}
		return ResponseEntity.ok(productos); // 200 ok
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Producto> obtenerPorId(@PathVariable String id){
		Producto producto = servicio.obtenerPorId(id);
		if(producto == null) {
			return ResponseEntity.notFound().build(); // 404 not found
		}
		return ResponseEntity.ok(producto); //200 ok
	}
	
	@PostMapping
	public ResponseEntity<Producto> agregarProducto(@RequestBody Producto producto){
		try {
			Producto nuevo = servicio.agregarProducto(producto);
			return ResponseEntity.status(HttpStatus.CREATED).body(nuevo); // 201 created
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // 500 error
		}
	}
	
	//eliminar
	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminarProducto(@PathVariable String id){
		try {
			servicio.eliminarProducto(id);
			return ResponseEntity.status(HttpStatus.CREATED).build();
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // 500 error
		}
	}

	
	//actualizar
	@PutMapping("/{id}")
	public ResponseEntity<Producto> obtenerPorId(@PathVariable String id, @RequestBody Producto producto){
		Producto actualizar = servicio.obtenerPorId(id);
		actualizar.setDes_prod(producto.getDes_prod());
		actualizar.setStk_prod(producto.getStk_prod());
		actualizar.setPre_prod(producto.getPre_prod());
		actualizar.setIdmarca(producto.getIdmarca());
		if(producto == null) {
			return ResponseEntity.notFound().build(); // 404 not found
		}else {
			try {
				Producto nuevo = servicio.actualizarProducto(actualizar);
				return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
			}catch(Exception e) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
			}
		}
	}


}
