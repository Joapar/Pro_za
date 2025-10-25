package com.sneakers.models;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tb_usuarios")
@Data
public class Usuario {
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "nombre_completo", nullable = false, length = 100)
	    private String nombreCompleto;

	    @Column(nullable = false, unique = true, length = 100)
	    private String email;

	    @Column(nullable = false, unique = true, length = 100)
	    private String username;

	    @Column(nullable = false, length = 255)
	    private String password;

	    @ManyToOne
	    @JoinColumn(name = "rol_id", nullable = false)
	    private Rol rol;

}
