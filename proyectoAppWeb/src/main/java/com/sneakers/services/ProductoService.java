package com.sneakers.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sneakers.models.Producto;
import com.sneakers.repository.IProductoRepository;

@Service
public class ProductoService {
	
	@Autowired
	private IProductoRepository repoProd;
	
	public List<Producto> listarTodos(){
		return repoProd.findAll();
	}
	
	public Producto obtenerPorId(String id) {
		return repoProd.findById(id).orElse(null);
	}
	
	public Producto agregarProducto(Producto producto) {
		return repoProd.save(producto);
	}
	
	public Producto actualizarProducto(Producto producto) {
		return repoProd.save(producto);
	}
	
	public void eliminarProducto(String id) {
		repoProd.deleteById(id);
	}

}
