package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tipo_identificacion", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoIdentificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tipo_identificacion_seq")
    @SequenceGenerator(name = "tipo_identificacion_seq", sequenceName = "solicitudes.tipo_identificacion_id_tipo_identificacion_seq", allocationSize = 1)
    @Column(name = "id_tipo_identificacion")
    private Integer idTipoIdentificacion;

    @Size(max = 15)
    @Column(name = "nombre_identificacion", length = 15)
    private String nombreIdentificacion;
}
