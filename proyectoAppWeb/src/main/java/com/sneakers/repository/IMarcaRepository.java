package com.sneakers.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sneakers.models.Marca;

@Repository
public interface IMarcaRepository extends JpaRepository<Marca, Integer> {

}
