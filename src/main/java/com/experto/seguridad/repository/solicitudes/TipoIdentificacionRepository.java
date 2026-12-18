package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.TipoIdentificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TipoIdentificacionRepository extends JpaRepository<TipoIdentificacion, Integer> {
    Optional<TipoIdentificacion> findByNombreIdentificacionIgnoreCase(String nombreIdentificacion);
}
