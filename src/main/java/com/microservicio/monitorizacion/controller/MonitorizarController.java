package com.microservicio.monitorizacion.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservicio.monitorizacion.model.AlertaError;
import com.microservicio.monitorizacion.model.Sistema;
import com.microservicio.monitorizacion.service.MonitorizarService;

@RestController
@RequestMapping("/api/v1/monitorizar")
public class MonitorizarController {
    @Autowired

    private MonitorizarService monitorizacionService;

    // MONITORIZAR SISTEMA
    @PutMapping("/monitorizar/{id}")
    public Sistema monitorizarSistema(
            @PathVariable Long idSistema, Long idAdministrador) {

        return monitorizacionService.monitorizarSistema(idSistema,idAdministrador);
    }

    // VISUALIZAR SISTEMA
    @GetMapping("/sistema/{id}")
    public Sistema visualizarSistema(
            @PathVariable Long id) {

        return monitorizacionService
                .visualizarSistema(id);
    }

    // GENERAR ALERTA
    @PostMapping("/alerta")
    public AlertaError generarAlerta(
            @RequestBody AlertaError alertaError, Long idAdministrador) {

        return monitorizacionService
                .generarAlerta(alertaError, idAdministrador);
    }

    // OBTENER ESTADO DEL SISTEMA
    @GetMapping("/estado/{id}")
    public String obtenerEstado(
            @PathVariable Long id) {

        return monitorizacionService
                .obtenerEstado(id);
    }

    // GENERAR MÉTRICAS
    @PutMapping("/metricas/{id}")
    public Sistema generarMetricas(
            @PathVariable Long id) {

        return monitorizacionService
                .generarMetricas(id);
    }

    // ENVIAR NOTIFICACIÓN
    @PostMapping("/notificacion/{id}")
    public String enviarNotificacion(
            @PathVariable Long id) {

        return monitorizacionService
                .enviarNotificacion(id);
    }
}
