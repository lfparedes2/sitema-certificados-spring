package com.experto.seguridad.dto.seguridad;

import com.fasterxml.jackson.annotation.JsonFormat;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import tools.jackson.databind.ext.javatime.deser.LocalDateDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateSerializer;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public record UsuarioSessionDto(
        Long idUsuario,
        String username,
        String nombre,
        String email,
        String cedula,
        String tipo,
        @JsonSerialize(using = LocalDateSerializer.class)
        @JsonDeserialize(using = LocalDateDeserializer.class)
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate fechaCaducidaPasaporte,
        List<String> rolesCodigos,
        List<MenuInfo> menus
) implements Serializable {
    public record MenuInfo(
            Long idMenu,
            String etiqueta,
            String accion,
            String img,
            Integer orden,
            Long idMenuPadre
    ) implements Serializable {
    }
}