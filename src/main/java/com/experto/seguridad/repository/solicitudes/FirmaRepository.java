package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Firma;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FirmaRepository extends JpaRepository<Firma, Long> {
    Optional<Firma> findByUid(String uid);

    Optional<Firma> findBySerialNumber(String serialNumber);

    List<Firma> findByEstado(String estado);

    List<Firma> findByEstadoAndEstadoFirma(String estado, String estadoFirma);
}
