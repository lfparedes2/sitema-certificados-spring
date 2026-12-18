package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Reverso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReversoRepository extends JpaRepository<Reverso, Long> {
    List<Reverso> findBySolicitudIdSolicitud(Integer idSolicitud);

    Optional<Reverso> findByNumeroCertificado(String numeroCertificado);

    List<Reverso> findByIdCertificado(Long idCertificado);
}
