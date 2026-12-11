package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "sector_tramite_base", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"sector", "tramite", "baseLegal"})
@EqualsAndHashCode(exclude = {"sector", "tramite", "baseLegal"})
public class SectorTramiteBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sector_tramite_base_seq")
    @SequenceGenerator(name = "sector_tramite_base_seq", sequenceName = "solicitudes.sector_tramite_base_id_sector_tramite_base_seq", allocationSize = 1)
    @Column(name = "id_sector_tramite_base")
    private Integer idSectorTramiteBase;

    @Size(max = 1)
    @Column(name = "estado", length = 1)
    private String estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sector", foreignKey = @ForeignKey(name = "fk_id_sector"))
    private Sector sector;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tramite", foreignKey = @ForeignKey(name = "fk_id_tramite"))
    private Tramite tramite;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_base_legal", foreignKey = @ForeignKey(name = "fk_base_legal"))
    private BaseLegal baseLegal;
}