package com.experto.seguridad.dto.solicitudes;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolicitudRequestDto {

    private Integer idSolicitud;

    @NotNull(message = "El tipo de identificación es obligatorio")
    private Integer idTipoIdentificacion;

    @NotBlank(message = "La identificación es obligatoria")
    @Size(max = 20, message = "La identificación no puede superar los 20 caracteres")
    private String identificacion;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 60)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 60)
    private String apellido;

    @NotNull(message = "La nacionalidad es obligatoria")
    private Integer idNacionalidad;

    @NotNull(message = "La ciudad es obligatoria")
    private Integer idCiudad;

    @Size(max = 100)
    private String direccionDomicilio;

    @Size(max = 15)
    private String telefonoCelular;

    @Size(max = 15)
    private String telefonoConvencional;

    @Email(message = "El formato del correo electrónico no es válido")
    @Size(max = 100)
    private String correoElectronico;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaCaducidadPasaporte;

    @Size(max = 10)
    private String tipoCertificado;

    @NotNull(message = "El trámite / sector es obligatorio")
    private Integer idSectorTramiteBase;

    @NotNull(message = "La institución es obligatoria")
    private Integer idInstitucion;

    private Integer idDocumento;

    @Size(max = 30)
    private String parentesco;

    @Size(max = 12)
    private String numeroDactilar;

    @Size(max = 500)
    private String observaciones;
}
