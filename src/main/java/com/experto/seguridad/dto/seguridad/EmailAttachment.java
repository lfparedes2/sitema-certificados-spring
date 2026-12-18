package com.experto.seguridad.dto.seguridad;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Datos de un archivo que se adjuntará al correo.
 */
public record EmailAttachment(
        @NotBlank String nombre,
        @NotBlank String tipoContenido,
        @NotNull byte[] contenido
) {
    public EmailAttachment {
        contenido = contenido == null ? null : contenido.clone();
    }

    @Override
    public byte[] contenido() {
        return contenido == null ? null : contenido.clone();
    }
}
