package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tramite", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tramite {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tramite_seq")
    @SequenceGenerator(name = "tramite_seq", sequenceName = "solicitudes.tramite_id_tramite_seq", allocationSize = 1)
    @Column(name = "id_tramite")
    private Integer idTramite;

    @Size(max = 200)
    @Column(name = "nombre_tramite", length = 200)
    private String nombreTramite;
}
