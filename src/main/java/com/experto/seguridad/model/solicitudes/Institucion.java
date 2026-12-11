package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "institucion", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"sector"})
@EqualsAndHashCode(exclude = {"sector"})
public class Institucion {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "institucion_seq")
    @SequenceGenerator(name = "institucion_seq", sequenceName = "solicitudes.institucion_id_institucion_seq", allocationSize = 1)
    @Column(name = "id_institucion")
    private Integer idInstitucion;

    @Size(max = 15)
    @Column(name = "ruc_institucion", length = 15)
    private String rucInstitucion;

    @Size(max = 300)
    @Column(name = "razon_social", length = 300)
    private String razonSocial;

    @Size(max = 300)
    @Column(name = "nombre_comercial", length = 300)
    private String nombreComercial;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sector", foreignKey = @ForeignKey(name = "FK_ID_SECTOR"))
    private Sector sector;
}
