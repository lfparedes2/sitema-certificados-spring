package com.experto.seguridad.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TipoCertificadoSolicitudEnum {

    HOMONIMO_ANTECEDENTES("HOMONIMO", "Homónimo / Antecedentes"),
    FALLECIDOS("FALLECIDO", "Certificado de Fallecidos"),
    EXCLUSION("EXCLUSION", "Certificado de Exclusión");

    private final String codigo;
    private final String descripcion;

    public static TipoCertificadoSolicitudEnum fromCodigo(String codigo) {
        for (TipoCertificadoSolicitudEnum tipo : values()) {
            if (tipo.codigo.equalsIgnoreCase(codigo) || tipo.name().equalsIgnoreCase(codigo)) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Tipo de certificado no soportado: " + codigo);
    }
}
