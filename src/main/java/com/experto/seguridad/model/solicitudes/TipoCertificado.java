package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.time.OffsetDateTime;

@Entity
@Table(name = "tipo_certificado", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoCertificado {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tipo_certificado_seq")
    @SequenceGenerator(name = "tipo_certificado_seq", sequenceName = "solicitudes.tipo_certificado_id_seq", allocationSize = 1)
    @Column(name = "id_tipo_certificado")
    private Integer idTipoCertificado;

    @Size(max = 30)
    @Column(name = "tipo", length = 30)
    private String tipo;

    @Size(max = 15)
    @Column(name = "estado", length = 15)
    private String estado;

    @Column(name = "fecha_creacion")
    private LocalTime fechaCreacion;

    @Column(name = "id_usuario_creacion")
    private Integer idUsuarioCreacion;

    @Column(name = "fecha_ultima_modificacion")
    private OffsetDateTime fechaUltimaModificacion;

    @Column(name = "id_usuario_ultima_modificacion")
    private Integer idUsuarioUltimaModificacion;
}
