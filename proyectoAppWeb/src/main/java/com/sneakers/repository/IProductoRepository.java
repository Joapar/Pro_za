package com.sneakers.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sneakers.models.Producto;

@Repository
public interface IProductoRepository extends JpaRepository<Producto, String> {

}
