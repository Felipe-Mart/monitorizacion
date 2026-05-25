package com.microservicio.monitorizacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservicio.monitorizacion.model.Sistema;

public interface SistemaRepository extends JpaRepository<Sistema, Long>{
    
}
