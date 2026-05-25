package com.microservicio.monitorizacion.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservicio.monitorizacion.model.CopiaSeguridad;
import com.microservicio.monitorizacion.model.Respaldo;
import com.microservicio.monitorizacion.service.RespaldoService;

@RestController
@RequestMapping("/api/v1/respaldos")
public class RespaldoController {
    @Autowired
    private RespaldoService respaldoService;

    @PostMapping
    public Respaldo crearRespaldo(@RequestBody Respaldo respaldo, Long idAdministrador) {
        return respaldoService.crearRespaldo(respaldo, idAdministrador);
    }

    @PutMapping("/{id}")
    public String restaurarRespaldo(@PathVariable Long id) {
        return respaldoService.restaurarRespaldo(id);
    }

    @PostMapping("/copia")
    public CopiaSeguridad programarCopia(@RequestBody CopiaSeguridad copiaSeguridad) {
        return respaldoService.programarCopia(copiaSeguridad);
    }

    @GetMapping
    public List<Respaldo> listarRespaldos() {
        return respaldoService.listarRespaldos();
    }
}
