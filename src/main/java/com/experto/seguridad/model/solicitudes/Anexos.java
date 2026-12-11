package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "anexos", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"solicitud", "requisito"})
@EqualsAndHashCode(exclude = {"solicitud", "requisito"})
public class Anexos {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "anexos_seq")
    @SequenceGenerator(name = "anexos_seq", sequenceName = "solicitudes.anexos_id_anexo_seq", allocationSize = 1)
    @Column(name = "id_anexo")
    private Integer idAnexo;

    @Size(max = 60)
    @Column(name = "nombre_aleatorio", length = 60)
    private String nombreAleatorio;

    @Size(max = 60)
    @Column(name = "ruta", length = 60)
    private String ruta;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_solicitud", nullable = false, foreignKey = @ForeignKey(name = "fk_id_solicitud"))
    private Solicitud solicitud;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_requisito", nullable = false, foreignKey = @ForeignKey(name = "fk_id_requisito"))
    private Requisitos requisito;
}
