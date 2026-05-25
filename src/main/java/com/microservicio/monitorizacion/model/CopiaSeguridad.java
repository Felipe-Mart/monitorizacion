package com.microservicio.monitorizacion.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "copia_seguridad")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CopiaSeguridad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCopia;

    private String frecuencia;

    private LocalDate fechaProgramada;

    // referencia al respaldo
    private Long idRespaldo;
}
