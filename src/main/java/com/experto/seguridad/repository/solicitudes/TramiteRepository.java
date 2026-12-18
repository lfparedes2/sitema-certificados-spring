package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Tramite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TramiteRepository extends JpaRepository<Tramite, Integer> {
    Optional<Tramite> findByNombreTramiteIgnoreCase(String nombreTramite);

    List<Tramite> findAllByOrderByNombreTramiteAsc();
}
