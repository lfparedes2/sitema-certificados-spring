package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Nacionalidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NacionalidadRepository extends JpaRepository<Nacionalidad, Integer> {
    Optional<Nacionalidad> findByNombreNacionalidadIgnoreCase(String nombreNacionalidad);

    List<Nacionalidad> findAllByOrderByNombreNacionalidadAsc();
}
