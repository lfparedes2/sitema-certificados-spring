package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Sector;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SectorRepository extends JpaRepository<Sector, Integer> {
    Optional<Sector> findByNombreSectorIgnoreCase(String nombreSector);

    List<Sector> findAllByOrderByNombreSectorAsc();
}
