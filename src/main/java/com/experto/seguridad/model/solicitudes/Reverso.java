package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reverso", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"solicitud"})
@EqualsAndHashCode(exclude = {"solicitud"})
public class Reverso {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reverso_seq")
    @SequenceGenerator(name = "reverso_seq", sequenceName = "solicitudes.reverso_id_seq", allocationSize = 1)
    @Column(name = "id_reverso")
    private Long idReverso;

    @Column(name = "id_certificado")
    private Long idCertificado;

    @NotNull
    @Column(name = "id_usuario_creacion", nullable = false)
    private Long idUsuarioCreacion;

    @NotNull
    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Size(max = 60)
    @Column(name = "numero_certificado", length = 60)
    private String numeroCertificado;

    @Size(max = 300)
    @Column(name = "observacion", length = 300)
    private String observacion;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_solicitud", nullable = false, foreignKey = @ForeignKey(name = "fk_solicitud"))
    private Solicitud solicitud;
}
