package com.microservicio.monitorizacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservicio.monitorizacion.model.AlertaError;

public interface AlertaErrorRepository extends JpaRepository<AlertaError, Long> {
    
}
