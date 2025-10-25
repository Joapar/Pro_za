package com.sneakers.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tb_productos")
@Data
public class Producto {
	@Id
	private String id_prod;
	private String des_prod;
	private int stk_prod;
	private double pre_prod;
	private int idmarca;
	
	@ManyToOne
	@JoinColumn(name = "idmarca", referencedColumnName = "idmarca", insertable = false, updatable = false)
	private Marca objMarca;

}

