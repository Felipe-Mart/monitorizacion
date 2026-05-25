package com.microservicio.monitorizacion.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sistema")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sistema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSistema;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String estado;

    @Column(nullable = false)
    private Double rendimientoCPU;

    @Column(nullable = false)
    private Double rendimientoMemoria;

    @Column(nullable = false)
    private LocalDate fechaMonitoreo;
}
