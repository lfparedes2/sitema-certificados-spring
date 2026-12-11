package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "certificados", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"institucion", "sectorTramiteBase", "tipoCertificado", "documento", "nacionalidad", "solicitud"})
@EqualsAndHashCode(exclude = {"institucion", "sectorTramiteBase", "tipoCertificado", "documento", "nacionalidad", "solicitud"})
public class Certificados {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "certificados_seq")
    @SequenceGenerator(name = "certificados_seq", sequenceName = "solicitudes.certificados_id_seq", allocationSize = 1)
    @Column(name = "id_certificado")
    private Integer idCertificado;

    @Size(max = 15)
    @Column(name = "identificacion_solicitante", length = 15)
    private String identificacionSolicitante;

    @Size(max = 70)
    @Column(name = "apellidos", length = 70)
    private String apellidos;

    @Size(max = 70)
    @Column(name = "nombres", length = 70)
    private String nombres;

    @Size(max = 40)
    @Column(name = "codigo_barras", length = 40)
    private String codigoBarras;

    @Column(name = "fecha_emision")
    private LocalDateTime fechaEmision;

    @Size(max = 40)
    @Column(name = "numero_certificado", length = 40)
    private String numeroCertificado;

    @Size(max = 2)
    @Column(name = "homonimo", length = 2)
    private String homonimo;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "id_usuario_creacion")
    private Integer idUsuarioCreacion;

    @Column(name = "fecha_ultima_modificacion")
    private LocalDateTime fechaUltimaModificacion;

    @Column(name = "id_usuario_ultima_modificacion")
    private Integer idUsuarioUltimaModificacion;

    @Size(max = 20)
    @Column(name = "tipo_emision", length = 20)
    private String tipoEmision;

    @Column(name = "id_sentenciado_cabecera")
    private Integer idSentenciadoCabecera;

    @Size(max = 20)
    @Column(name = "ip", length = 20)
    private String ip;

    @Size(max = 1)
    @Column(name = "estado", length = 1)
    private String estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_institucion", foreignKey = @ForeignKey(name = "id_institucion_fk"))
    private Institucion institucion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sector_tramite_base", foreignKey = @ForeignKey(name = "id_sector_tramite_base_fk"))
    private SectorTramiteBase sectorTramiteBase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_certificado", foreignKey = @ForeignKey(name = "id_tipo_certificado_fk"))
    private TipoCertificado tipoCertificado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_documento", foreignKey = @ForeignKey(name = "id_documento_fk"))
    private Documento documento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nacionalidad", foreignKey = @ForeignKey(name = "id_nacionalidad_fk"))
    private Nacionalidad nacionalidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_solicitud", foreignKey = @ForeignKey(name = "id_solicitud_fk"))
    private Solicitud solicitud;
}
