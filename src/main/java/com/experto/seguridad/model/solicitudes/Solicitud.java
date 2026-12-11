package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "solicitud", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"nacionalidad", "documento", "tipoIdentificacion", "sectorTramiteBase", "institucion", "ciudad", "anexos", "certificados", "reversos"})
@EqualsAndHashCode(exclude = {"nacionalidad", "documento", "tipoIdentificacion", "sectorTramiteBase", "institucion", "ciudad", "anexos", "certificados", "reversos"})
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "solicitud_seq")
    @SequenceGenerator(name = "solicitud_seq", sequenceName = "solicitudes.solicitud_id_solicitud_seq", allocationSize = 1)
    @Column(name = "id_solicitud")
    private Integer idSolicitud;

    @NotNull
    @Column(name = "id_usuario", nullable = false)
    private Long idUsuario;

    @NotBlank
    @Size(max = 20)
    @Column(name = "identificacion", nullable = false, length = 20)
    private String identificacion;

    @Size(max = 60)
    @Column(name = "nombre", length = 60)
    private String nombre;

    @Size(max = 60)
    @Column(name = "apellido", length = 60)
    private String apellido;

    @Size(max = 100)
    @Column(name = "direccion_domicilio", length = 100)
    private String direccionDomicilio;

    @Size(max = 15)
    @Column(name = "telefono_celular", length = 15)
    private String telefonoCelular;

    @Size(max = 15)
    @Column(name = "telefono_convencional", length = 15)
    private String telefonoConvencional;

    @Size(max = 100)
    @Column(name = "correo_electronico", length = 100)
    private String correoElectronico;

    @Column(name = "fecha_caducidad_pasaporte")
    private LocalDate fechaCaducidadPasaporte;

    @Size(max = 10)
    @Column(name = "tipo_certificado", length = 10)
    private String tipoCertificado;

    @Column(name = "fecha_solicitud")
    private LocalDateTime fechaSolicitud;

    @Column(name = "fecha_despacho")
    private LocalDateTime fechaDespacho;

    @Size(max = 15)
    @Column(name = "estado", length = 15)
    private String estado;

    @Size(max = 500)
    @Column(name = "observaciones", length = 500)
    private String observaciones;

    @Size(max = 30)
    @Column(name = "parentesco", length = 30)
    private String parentesco;

    @Size(max = 12)
    @Column(name = "numero_dactilar", length = 12)
    private String numeroDactilar;

    @Column(name = "id_usuario_ult_modifi")
    private Long idUsuarioUltModifi;

    @Column(name = "fecha_ultima_modifi")
    private LocalDateTime fechaUltimaModifi;

    @Size(max = 60)
    @Column(name = "numero_certificado", length = 60)
    private String numeroCertificado;

    @Size(max = 20)
    @Column(name = "numero_solicitud", length = 20)
    private String numeroSolicitud;

    @Size(max = 50)
    @Column(name = "responsable", length = 50)
    private String responsable;

    @Column(name = "excluido")
    private Integer excluido;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nacionalidad", nullable = false, foreignKey = @ForeignKey(name = "fk_id_nacionalidad"))
    private Nacionalidad nacionalidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_documento", foreignKey = @ForeignKey(name = "fk_id_documento"))
    private Documento documento;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_identificacion", nullable = false, foreignKey = @ForeignKey(name = "fk_id_tipo_identificacion"))
    private TipoIdentificacion tipoIdentificacion;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sector_tramite_base", nullable = false, foreignKey = @ForeignKey(name = "fk_id_sector_tramite_base"))
    private SectorTramiteBase sectorTramiteBase;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_institucion", nullable = false, foreignKey = @ForeignKey(name = "fk_id_institucion"))
    private Institucion institucion;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ciudad", nullable = false, foreignKey = @ForeignKey(name = "fk_id_ciudad"))
    private Ciudad ciudad;

    @OneToMany(mappedBy = "solicitud", fetch = FetchType.LAZY)
    private List<Anexos> anexos;

    @OneToMany(mappedBy = "solicitud", fetch = FetchType.LAZY)
    private List<Certificados> certificados;

    @OneToMany(mappedBy = "solicitud", fetch = FetchType.LAZY)
    private List<Reverso> reversos;
}
