package com.example.apiprueba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.apiprueba.models.OrdeneEntity;

@Repository
public interface OrdenRepositorio extends JpaRepository<OrdeneEntity,Long>{

}
