package com.microservicio.monitorizacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservicio.monitorizacion.model.CopiaSeguridad;

public interface CopiaSeguridadRepository extends JpaRepository<CopiaSeguridad, Long>{
    
}
