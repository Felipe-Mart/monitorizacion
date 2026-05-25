package com.microservicio.monitorizacion.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservicio.monitorizacion.dto.AdministradorDTO;
import com.microservicio.monitorizacion.model.AlertaError;
import com.microservicio.monitorizacion.model.Sistema;
import com.microservicio.monitorizacion.repository.AlertaErrorRepository;
import com.microservicio.monitorizacion.repository.SistemaRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class MonitorizarService {
    @Autowired
    private SistemaRepository sistemaRepository;
    private AlertaErrorRepository alertaErrorRepository;
    private RestTemplate restTemplate;

    // OBTENER ADMINISTRADOR
    private AdministradorDTO obtenerAdministrador(
            Long idAdministrador) {

        String url =
                "http://localhost:8081/api/administradores/"
                + idAdministrador;

        return restTemplate.getForObject(
                url,
                AdministradorDTO.class);
    }

    // MONITORIZAR SISTEMA
    public Sistema monitorizarSistema(
            Long idSistema,
            Long idAdministrador) {

        AdministradorDTO admin =
                obtenerAdministrador(idAdministrador);

        if (admin == null) {

            throw new RuntimeException(
                    "Administrador no encontrado");
        }

        Sistema sistema = sistemaRepository.findById(idSistema)
                .orElse(null);

        if (sistema != null) {

            sistema.setFechaMonitoreo(LocalDate.now());

            if (sistema.getRendimientoCPU() > 90) {

                AlertaError alerta = new AlertaError();

                alerta.setTipoError("ALTO CONSUMO CPU");

                alerta.setDescripcion(
                        "El sistema superó el 90% de CPU");

                alerta.setNivelCriticidad("ALTA");

                alerta.setFecha(LocalDate.now());

                alerta.setIdSistema(
                        sistema.getIdSistema());

                alerta.setIdAdministrador(
                        idAdministrador);

                alertaErrorRepository.save(alerta);
            }

            return sistemaRepository.save(sistema);
        }

        return null;
    }

    // VISUALIZAR SISTEMA
    public Sistema visualizarSistema(Long idSistema) {

        return sistemaRepository.findById(idSistema)
                .orElse(null);
    }

    // GENERAR ALERTA
    public AlertaError generarAlerta(
            AlertaError alertaError,
            Long idAdministrador) {

        AdministradorDTO admin =
                obtenerAdministrador(idAdministrador);

        if (admin == null) {

            throw new RuntimeException(
                    "Administrador no encontrado");
        }

        alertaError.setFecha(LocalDate.now());

        alertaError.setIdAdministrador(
                idAdministrador);

        return alertaErrorRepository.save(alertaError);
    }

    // OBTENER ESTADO
    public String obtenerEstado(Long idSistema) {

        Sistema sistema = sistemaRepository.findById(idSistema)
                .orElse(null);

        if (sistema != null) {

            return sistema.getEstado();
        }

        return "Sistema no encontrado";
    }

    // GENERAR MÉTRICAS
    public Sistema generarMetricas(Long idSistema) {

        Sistema sistema = sistemaRepository.findById(idSistema)
                .orElse(null);

        if (sistema != null) {

            sistema.setRendimientoCPU(75.0);

            sistema.setRendimientoMemoria(60.0);

            sistema.setFechaMonitoreo(LocalDate.now());

            return sistemaRepository.save(sistema);
        }

        return null;
    }

    // ENVIAR NOTIFICACIÓN
    public String enviarNotificacion(Long idAlerta) {

        AlertaError alerta =
                alertaErrorRepository.findById(idAlerta)
                        .orElse(null);

        if (alerta != null) {

            return "Notificación enviada al administrador";
        }

        return "Alerta no encontrada";
    }
}
