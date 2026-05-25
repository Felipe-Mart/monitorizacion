package com.microservicio.monitorizacion.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "respaldo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Respaldo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRespaldo;

    private Long idAdministrador;

    @Column(nullable = false)
    private LocalDate fechaCreacion;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoRespaldo tipoRespaldo;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoRespaldo estado;

    @Column(nullable = false)
    private String rutaArchivo;
}
