package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.SectorTramiteBase;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SectorTramiteBaseRepository extends JpaRepository<SectorTramiteBase, Integer> {

    @EntityGraph(attributePaths = {"sector", "tramite", "baseLegal"})
    List<SectorTramiteBase> findByEstado(String estado);

    @EntityGraph(attributePaths = {"sector", "tramite", "baseLegal"})
    List<SectorTramiteBase> findBySectorIdSectorAndEstado(Integer idSector, String estado);

    Optional<SectorTramiteBase> findBySectorIdSectorAndTramiteIdTramiteAndBaseLegalIdBaseLegal(
            Integer idSector,
            Integer idTramite,
            Integer idBaseLegal
    );
}
