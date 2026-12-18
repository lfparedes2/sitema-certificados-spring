package com.experto.seguridad.dto.solicitudes;

import lombok.Builder;

@Builder
public record AnexoResponseDto(
        Integer idAnexo,
        Integer idRequisito,
        String nombreRequisito,
        String nombreAleatorio,
        String ruta
) {}
