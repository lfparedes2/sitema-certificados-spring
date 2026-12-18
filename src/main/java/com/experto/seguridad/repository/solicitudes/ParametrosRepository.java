package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Parametros;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParametrosRepository extends JpaRepository<Parametros, Integer> {
    Optional<Parametros> findByCodigoAndEstado(String codigo, String estado);

    Optional<Parametros> findByNombreParametroIgnoreCase(String nombreParametro);

    List<Parametros> findByEstado(String estado);
}
