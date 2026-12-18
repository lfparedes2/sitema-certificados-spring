package com.experto.seguridad.dto.solicitudes;

import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Builder
public record SolicitudResponseDto(
        Integer idSolicitud,
        String numeroSolicitud,
        String numeroCertificado,
        String estado,
        LocalDateTime fechaSolicitud,
        LocalDateTime fechaDespacho,
        String tipoIdentificacion,
        String identificacion,
        String nombreCompleto,
        String nacionalidad,
        String ciudad,
        String correoElectronico,
        String telefonoCelular,
        LocalDate fechaCaducidadPasaporte,
        String institucion,
        String sector,
        String tramite,
        String baseLegal,
        String responsable,
        String observaciones,
        List<AnexoResponseDto> anexos
) {}
