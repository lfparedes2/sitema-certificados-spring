package com.experto.seguridad.dto.solicitudes;

import com.experto.seguridad.model.solicitudes.*;
import lombok.Builder;

import java.util.List;

@Builder
public record CatalogosSolicitudDto(
        List<TipoIdentificacion> tiposIdentificacion,
        List<Nacionalidad> nacionalidades,
        List<Ciudad> ciudades,
        List<Sector> sectores,
        List<Institucion> instituciones,
        List<SectorTramiteBase> sectoresTramitesBases,
        List<Requisitos> requisitosActivos,
        List<TipoCertificado> tiposCertificado
) {}
