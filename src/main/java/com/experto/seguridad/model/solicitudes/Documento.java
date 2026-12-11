package com.experto.seguridad.model.solicitudes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "documento", schema = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Documento {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "documento_seq")
    @SequenceGenerator(name = "documento_seq", sequenceName = "solicitudes.documento_id_documento_seq", allocationSize = 1)
    @Column(name = "id_documento")
    private Integer idDocumento;

    @Size(max = 80)
    @Column(name = "nombre_documento", length = 80)
    private String nombreDocumento;

    @Size(max = 50)
    @Column(name = "ruta_documento", length = 50)
    private String rutaDocumento;

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;

    @Size(max = 800)
    @Column(name = "texto_inicial", length = 800)
    private String textoInicial;
}
