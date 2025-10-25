package com.sneakers.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tb_marcas")
@Data
public class Marca {
	@Id
	private int idmarca;
	private String descripcion;

}
