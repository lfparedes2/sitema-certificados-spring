package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "nacionalidad", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Nacionalidad {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "nacionalidad_seq")
    @SequenceGenerator(name = "nacionalidad_seq", sequenceName = "solicitudes.nacionalidad_id_nacionalidad_seq", allocationSize = 1)
    @Column(name = "id_nacionalidad")
    private Integer idNacionalidad;

    @Size(max = 50)
    @Column(name = "nombre_nacionalidad", length = 50)
    private String nombreNacionalidad;
}
