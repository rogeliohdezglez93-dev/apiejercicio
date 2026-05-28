package com.example.apiprueba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.apiprueba.models.ProductoEntity;

@Repository
public interface ProductoRepositorio extends JpaRepository<ProductoEntity,Long> {
	
	ProductoEntity findByCodigo(String codigo);
	
	

}
