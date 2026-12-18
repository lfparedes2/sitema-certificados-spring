package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Documento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DocumentoRepository extends JpaRepository<Documento, Integer> {
    Optional<Documento> findByNombreDocumentoIgnoreCase(String nombreDocumento);
}
