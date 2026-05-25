package com.microservicio.monitorizacion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdministradorDTO {

    private Long idAdministrador;
    private String nombre;
    private String email;
}

