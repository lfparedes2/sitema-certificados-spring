package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "requisitos", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Requisitos {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "requisitos_seq")
    @SequenceGenerator(name = "requisitos_seq", sequenceName = "solicitudes.requisitos_id_requisito_seq", allocationSize = 1)
    @Column(name = "id_requisito")
    private Integer idRequisito;

    @Size(max = 150)
    @Column(name = "nombre_requisito", length = 150)
    private String nombreRequisito;

    @Size(max = 10)
    @Column(name = "tipo", length = 10)
    private String tipo;

    @Size(max = 10)
    @Column(name = "estado", length = 10)
    private String estado;
}
