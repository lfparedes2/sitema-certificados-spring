package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Institucion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InstitucionRepository extends JpaRepository<Institucion, Integer> {
    Optional<Institucion> findByRucInstitucion(String rucInstitucion);

    boolean existsByRucInstitucion(String rucInstitucion);

    List<Institucion> findBySectorIdSector(Integer idSector);
}
