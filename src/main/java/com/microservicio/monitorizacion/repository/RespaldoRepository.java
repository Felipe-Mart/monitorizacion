package com.microservicio.monitorizacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservicio.monitorizacion.model.Respaldo;

public interface RespaldoRepository extends JpaRepository<Respaldo, Long>{
    
}
