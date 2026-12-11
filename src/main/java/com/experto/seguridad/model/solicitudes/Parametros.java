package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "parametros", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Parametros {

    @Id
    @NotNull
    @Column(name = "id_parametro", nullable = false)
    private Integer idParametro;

    @Size(max = 350)
    @Column(name = "nombre_parametro", length = 350)
    private String nombreParametro;

    @Size(max = 7500)
    @Column(name = "valor_parametro", length = 7500)
    private String valorParametro;

    @Size(max = 100)
    @Column(name = "descripcion", length = 100)
    private String descripcion;

    @Size(max = 5)
    @Column(name = "codigo", length = 5)
    private String codigo;

    @NotBlank
    @Size(max = 10)
    @Column(name = "estado", nullable = false, length = 10)
    @Builder.Default
    private String estado = "A";
}
