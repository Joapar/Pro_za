package com.sneakers.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sneakers.models.Marca;
import com.sneakers.repository.IMarcaRepository;

@Service
public class MarcaService {
	
	@Autowired
	private IMarcaRepository repoMar;
	
	public List<Marca> listarTodos(){
		return repoMar.findAll();
	}
	
	public Marca obtenerPorId(Integer id) {
		return repoMar.findById(id).orElse(null);
	}
	
	public Marca agregarMarca(Marca marca) {
		return repoMar.save(marca);
	}
	
	public Marca actualizarMarca(Marca marca) {
		return repoMar.save(marca);
	}
	
	public void eliminarMarca(Integer id) {
		repoMar.deleteById(id);
	}

}
