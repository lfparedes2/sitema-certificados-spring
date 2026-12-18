package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.TipoCertificado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TipoCertificadoRepository extends JpaRepository<TipoCertificado, Integer> {
    List<TipoCertificado> findByEstado(String estado);

    Optional<TipoCertificado> findByTipoIgnoreCase(String tipo);
}
