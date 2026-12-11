package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ciudad", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ciudad {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ciudad_seq")
    @SequenceGenerator(name = "ciudad_seq", sequenceName = "solicitudes.ciudad_id_ciudad_seq", allocationSize = 1)
    @Column(name = "id_ciudad")
    private Integer idCiudad;

    @Size(max = 35)
    @Column(name = "nombre_ciudad", length = 35)
    private String nombreCiudad;
}