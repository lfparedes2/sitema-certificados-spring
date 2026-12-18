package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CiudadRepository extends JpaRepository<Ciudad, Integer> {
    Optional<Ciudad> findByNombreCiudadIgnoreCase(String nombreCiudad);

    List<Ciudad> findAllByOrderByNombreCiudadAsc();
}
