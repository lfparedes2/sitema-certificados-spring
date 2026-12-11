package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "firma", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Firma {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "firma_seq")
    @SequenceGenerator(name = "firma_seq", sequenceName = "solicitudes.firma_id_firma_seq", allocationSize = 1)
    @Column(name = "id_firma")
    private Long idFirma;

    @Size(max = 250)
    @Column(name = "nombre_archivo", length = 250)
    private String nombreArchivo;

    @Size(max = 150)
    @Column(name = "ruta", length = 150)
    private String ruta;

    @Size(max = 150)
    @Column(name = "contrasenia", length = 150)
    private String contrasenia;

    @Size(max = 150)
    @Column(name = "uid", length = 150)
    private String uid;

    @Size(max = 250)
    @Column(name = "emisor", length = 250)
    private String emisor;

    @Size(max = 30)
    @Column(name = "serial_number", length = 30)
    private String serialNumber;

    @Column(name = "fecha_emision")
    private LocalDateTime fechaEmision;

    @Column(name = "fecha_expiracion")
    private LocalDateTime fechaExpiracion;

    @Size(max = 10)
    @Column(name = "certificadora_acreditada", length = 10)
    private String certificadoraAcreditada;

    @Size(max = 15)
    @Column(name = "estado", length = 15)
    private String estado;

    @Size(max = 10)
    @Column(name = "estado_firma", length = 10)
    private String estadoFirma;

    @Size(max = 20)
    @Column(name = "tipo_firma", length = 20)
    private String tipoFirma;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "id_usuario_creacion")
    private Long idUsuarioCreacion;

    @Column(name = "fecha_ultima_modificacion")
    private LocalDateTime fechaUltimaModificacion;

    @Column(name = "id_usuario_ultima_modificacion")
    private Long idUsuarioUltimaModificacion;
}
