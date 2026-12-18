package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Anexos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AnexosRepository extends JpaRepository<Anexos, Integer> {
    List<Anexos> findBySolicitudIdSolicitud(Integer idSolicitud);

    Optional<Anexos> findBySolicitudIdSolicitudAndRequisitoIdRequisito(Integer idSolicitud, Integer idRequisito);
}
