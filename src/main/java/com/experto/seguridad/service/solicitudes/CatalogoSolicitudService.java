package com.experto.seguridad.service.solicitudes;

import com.experto.seguridad.dto.solicitudes.CatalogosSolicitudDto;
import com.experto.seguridad.model.solicitudes.Institucion;
import com.experto.seguridad.model.solicitudes.SectorTramiteBase;
import com.experto.seguridad.repository.solicitudes.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CatalogoSolicitudService {

    private final TipoIdentificacionRepository tipoIdentificacionRepository;
    private final NacionalidadRepository nacionalidadRepository;
    private final CiudadRepository ciudadRepository;
    private final SectorRepository sectorRepository;
    private final InstitucionRepository institucionRepository;
    private final SectorTramiteBaseRepository sectorTramiteBaseRepository;
    private final RequisitosRepository requisitosRepository;
    private final TipoCertificadoRepository tipoCertificadoRepository;

    public CatalogosSolicitudDto cargarCatalogosFormulario() {
        return CatalogosSolicitudDto.builder()
                .tiposIdentificacion(tipoIdentificacionRepository.findAll())
                .nacionalidades(nacionalidadRepository.findAllByOrderByNombreNacionalidadAsc())
                .ciudades(ciudadRepository.findAllByOrderByNombreCiudadAsc())
                .sectores(sectorRepository.findAllByOrderByNombreSectorAsc())
                .instituciones(institucionRepository.findAll())
                .sectoresTramitesBases(sectorTramiteBaseRepository.findByEstado("A"))
                .requisitosActivos(requisitosRepository.findByEstado("A"))
                .tiposCertificado(tipoCertificadoRepository.findByEstado("A"))
                .build();
    }

    public List<Institucion> listarInstitucionesPorSector(Integer idSector) {
        return institucionRepository.findBySectorIdSector(idSector);
    }

    public List<SectorTramiteBase> listarTramitesPorSector(Integer idSector) {
        return sectorTramiteBaseRepository.findBySectorIdSectorAndEstado(idSector, "A");
    }
}
