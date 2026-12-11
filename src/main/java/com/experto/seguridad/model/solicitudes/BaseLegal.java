package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "base_legal", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BaseLegal {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "base_legal_seq")
    @SequenceGenerator(name = "base_legal_seq", sequenceName = "solicitudes.base_legal_id_base_legal_seq", allocationSize = 1)
    @Column(name = "id_base_legal")
    private Integer idBaseLegal;

    @Size(max = 500)
    @Column(name = "base_legal", length = 500)
    private String baseLegal;
}
