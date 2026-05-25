package com.microservicio.monitorizacion.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservicio.monitorizacion.dto.AdministradorDTO;
import com.microservicio.monitorizacion.model.CopiaSeguridad;
import com.microservicio.monitorizacion.model.EstadoRespaldo;
import com.microservicio.monitorizacion.model.Respaldo;
import com.microservicio.monitorizacion.repository.CopiaSeguridadRepository;
import com.microservicio.monitorizacion.repository.RespaldoRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class RespaldoService {
    @Autowired
    private RespaldoRepository respaldoRepository;
    private CopiaSeguridadRepository copiaSeguridadRepository;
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

    // CREAR RESPALDO
    public Respaldo crearRespaldo(
            Respaldo respaldo,
            Long idAdministrador) {

        AdministradorDTO admin =
                obtenerAdministrador(idAdministrador);

        if (admin == null) {

            throw new RuntimeException(
                    "Administrador no encontrado");
        }

        respaldo.setFechaCreacion(LocalDate.now());

        respaldo.setEstado(
                EstadoRespaldo.COMPLETADO);

        respaldo.setIdAdministrador(
                idAdministrador);

        return respaldoRepository.save(respaldo);
    }

    // RESTAURAR RESPALDO
    public String restaurarRespaldo(Long idRespaldo) {

        Respaldo respaldo =
                respaldoRepository.findById(idRespaldo)
                        .orElse(null);

        if (respaldo != null) {

            return "Respaldo restaurado correctamente";
        }

        return "Respaldo no encontrado";
    }

    // PROGRAMAR COPIA
    public CopiaSeguridad programarCopia(
            CopiaSeguridad copiaSeguridad) {

        return copiaSeguridadRepository
                .save(copiaSeguridad);
    }

    // EJECUTAR COPIA
    public Respaldo ejecutarCopia(
            Long idCopia,
            Long idAdministrador) {

        AdministradorDTO admin =
                obtenerAdministrador(idAdministrador);

        if (admin == null) {

            throw new RuntimeException(
                    "Administrador no encontrado");
        }

        CopiaSeguridad copia =
                copiaSeguridadRepository.findById(idCopia)
                        .orElse(null);

        if (copia != null) {

            Respaldo respaldo = new Respaldo();

            respaldo.setFechaCreacion(LocalDate.now());

            respaldo.setEstado(
                    EstadoRespaldo.COMPLETADO);

            respaldo.setRutaArchivo(
                    "/respaldos/respaldo_" +
                    copia.getIdCopia() + ".zip");

            respaldo.setIdAdministrador(
                    idAdministrador);

            return respaldoRepository.save(respaldo);
        }

        return null;
    }

    // LISTAR RESPALDOS
    public List<Respaldo> listarRespaldos() {

        return respaldoRepository.findAll();
    }


}
