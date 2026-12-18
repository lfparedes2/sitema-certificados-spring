package com.experto.seguridad.dto.solicitudes;

import com.experto.seguridad.enums.EstadoSolicitudEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReversoRequestDto {

    @NotNull(message = "El ID de la solicitud es obligatorio")
    private Integer idSolicitud;

    private Long idCertificado;

    @NotNull(message = "Debe seleccionar el nuevo estado de la solicitud")
    private EstadoSolicitudEnum nuevoEstado;

    @NotBlank(message = "La observación del reverso es obligatoria")
    @Size(max = 300, message = "La observación no puede exceder los 300 caracteres")
    private String observacion;
}
