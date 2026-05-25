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
@Table(name = "alerta_error")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlertaError {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAlerta;

    private Long idAdministrador;

    private String tipoError;

    private String descripcion;

    private String nivelCriticidad;

    private LocalDate fecha;

    // REFERENCIA AL SISTEMA
    private Long idSistema;
}
