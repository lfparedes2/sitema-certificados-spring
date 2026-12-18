package com.experto.seguridad.service.solicitudes;

import com.experto.seguridad.dto.solicitudes.AnexoResponseDto;
import com.experto.seguridad.dto.solicitudes.ReversoRequestDto;
import com.experto.seguridad.dto.solicitudes.SolicitudRequestDto;
import com.experto.seguridad.dto.solicitudes.SolicitudResponseDto;
import com.experto.seguridad.enums.EstadoSolicitudEnum;
import com.experto.seguridad.enums.TipoCertificadoSolicitudEnum;
import com.experto.seguridad.model.solicitudes.*;
import com.experto.seguridad.repository.solicitudes.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final TipoIdentificacionRepository tipoIdentificacionRepository;
    private final NacionalidadRepository nacionalidadRepository;
    private final CiudadRepository ciudadRepository;
    private final SectorTramiteBaseRepository sectorTramiteBaseRepository;
    private final InstitucionRepository institucionRepository;
    private final DocumentoRepository documentoRepository;
    private final ReversoRepository reversoRepository;
    private final CertificadosRepository certificadosRepository;
    private final AnexoStorageService anexoStorageService;

    public String generarNumeroSolicitud() {
        Long secuencia = solicitudRepository.obtenerSiguienteNumeroSolicitud();
        int anioActual = LocalDate.now().getYear();
        return String.format("UAFE-%d-%06d", anioActual, secuencia);
    }

    @Transactional
    public SolicitudResponseDto crearSolicitudHomonimo(
            SolicitudRequestDto dto,
            Map<Integer, MultipartFile> archivos,
            Long idUsuarioSesion
    ) {
        return registrarSolicitudBase(
                TipoCertificadoSolicitudEnum.HOMONIMO_ANTECEDENTES,
                dto, archivos, idUsuarioSesion, 0
        );
    }

    @Transactional
    public SolicitudResponseDto crearSolicitudFallecidos(
            SolicitudRequestDto dto,
            Map<Integer, MultipartFile> archivos,
            Long idUsuarioSesion
    ) {
        if (dto.getParentesco() == null || dto.getParentesco().isBlank()) {
            throw new IllegalArgumentException("El parentesco con el fallecido es obligatorio.");
        }
        dto.setParentesco(dto.getParentesco().trim().toUpperCase());

        return registrarSolicitudBase(
                TipoCertificadoSolicitudEnum.FALLECIDOS,
                dto, archivos, idUsuarioSesion, 0
        );
    }

    @Transactional
    public SolicitudResponseDto crearSolicitudExclusion(
            SolicitudRequestDto dto,
            Map<Integer, MultipartFile> archivos,
            Long idUsuarioSesion
    ) {
        if (archivos == null || archivos.isEmpty()) {
            throw new IllegalArgumentException("Debe adjuntar al menos un documento de respaldo para la exclusión.");
        }

        return registrarSolicitudBase(
                TipoCertificadoSolicitudEnum.EXCLUSION,
                dto, archivos, idUsuarioSesion, 1
        );
    }

    private SolicitudResponseDto registrarSolicitudBase(
            TipoCertificadoSolicitudEnum tipoCertificado,
            SolicitudRequestDto dto,
            Map<Integer, MultipartFile> archivosPorRequisito,
            Long idUsuarioSesion,
            int excluido
    ) {
        TipoIdentificacion tipoId = tipoIdentificacionRepository.findById(dto.getIdTipoIdentificacion())
                .orElseThrow(() -> new IllegalArgumentException("Tipo de identificación inválido"));
        Nacionalidad nacionalidad = nacionalidadRepository.findById(dto.getIdNacionalidad())
                .orElseThrow(() -> new IllegalArgumentException("Nacionalidad inválida"));
        Ciudad ciudad = ciudadRepository.findById(dto.getIdCiudad())
                .orElseThrow(() -> new IllegalArgumentException("Ciudad inválida"));
        SectorTramiteBase sectorTramiteBase = sectorTramiteBaseRepository.findById(dto.getIdSectorTramiteBase())
                .orElseThrow(() -> new IllegalArgumentException("Sector/Trámite inválido"));
        Institucion institucion = institucionRepository.findById(dto.getIdInstitucion())
                .orElseThrow(() -> new IllegalArgumentException("Institución inválida"));

        Documento documento = dto.getIdDocumento() != null
                ? documentoRepository.findById(dto.getIdDocumento()).orElse(null)
                : null;

        String numeroSolicitud = generarNumeroSolicitud();

        Solicitud solicitud = Solicitud.builder()
                .idUsuario(idUsuarioSesion)
                .numeroSolicitud(numeroSolicitud)
                .tipoCertificado(tipoCertificado.getCodigo())
                .tipoIdentificacion(tipoId)
                .identificacion(dto.getIdentificacion().trim())
                .nombre(dto.getNombre().trim().toUpperCase())
                .apellido(dto.getApellido().trim().toUpperCase())
                .nacionalidad(nacionalidad)
                .ciudad(ciudad)
                .direccionDomicilio(dto.getDireccionDomicilio())
                .telefonoCelular(dto.getTelefonoCelular())
                .telefonoConvencional(dto.getTelefonoConvencional())
                .correoElectronico(dto.getCorreoElectronico())
                .fechaCaducidadPasaporte(dto.getFechaCaducidadPasaporte())
                .sectorTramiteBase(sectorTramiteBase)
                .institucion(institucion)
                .documento(documento)
                .parentesco(dto.getParentesco())
                .numeroDactilar(dto.getNumeroDactilar())
                .observaciones(dto.getObservaciones())
                .fechaSolicitud(LocalDateTime.now())
                .estado(EstadoSolicitudEnum.EN_PROCESO.name())
                .excluido(excluido)
                .build();

        Solicitud guardada = solicitudRepository.save(solicitud);

        if (archivosPorRequisito != null && !archivosPorRequisito.isEmpty()) {
            archivosPorRequisito.forEach((idRequisito, file) -> {
                if (file != null && !file.isEmpty()) {
                    anexoStorageService.guardarAnexo(guardada, idRequisito, file);
                }
            });
        }

        log.info("Solicitud [{}] creada: {} por usuario ID {}", tipoCertificado.getCodigo(), numeroSolicitud, idUsuarioSesion);
        return mapToResponseDto(guardada);
    }

    @Transactional
    public void reversarSolicitudAprobada(ReversoRequestDto dto, Long idUsuarioSesion) {
        Solicitud solicitud = solicitudRepository.findById(dto.getIdSolicitud())
                .orElseThrow(() -> new IllegalArgumentException("Solicitud no encontrada: " + dto.getIdSolicitud()));

        if (!EstadoSolicitudEnum.APROBADO.name().equals(solicitud.getEstado())) {
            throw new IllegalStateException("Solo se pueden reversar solicitudes que se encuentren en estado APROBADO.");
        }

        if (dto.getNuevoEstado() == EstadoSolicitudEnum.APROBADO) {
            throw new IllegalArgumentException("El nuevo estado del reverso debe ser distinto de APROBADO.");
        }

        Reverso reverso = Reverso.builder()
                .solicitud(solicitud)
                .idCertificado(dto.getIdCertificado())
                .numeroCertificado(solicitud.getNumeroCertificado())
                .observacion(dto.getObservacion())
                .idUsuarioCreacion(idUsuarioSesion)
                .fechaCreacion(LocalDateTime.now())
                .build();
        reversoRepository.save(reverso);

        if (dto.getIdCertificado() != null) {
            certificadosRepository.findById(dto.getIdCertificado().intValue()).ifPresent(cert -> {
                cert.setEstado("I");
                cert.setFechaUltimaModificacion(LocalDateTime.now());
                cert.setIdUsuarioUltimaModificacion(idUsuarioSesion.intValue());
                certificadosRepository.save(cert);
            });
        }

        solicitud.setEstado(dto.getNuevoEstado().name());
        solicitud.setFechaDespacho(null);
        solicitud.setObservaciones("REVERSO: " + dto.getObservacion());
        solicitud.setIdUsuarioUltModifi(idUsuarioSesion);
        solicitud.setFechaUltimaModifi(LocalDateTime.now());

        solicitudRepository.save(solicitud);
    }

    @Transactional(readOnly = true)
    public Page<SolicitudResponseDto> listarPorUsuarioPaginado(Long idUsuario, int page, int size) {
        int paginaSegura = Math.max(page, 0);
        Pageable pageable = PageRequest.of(paginaSegura, size);
        return solicitudRepository.findByIdUsuarioOrderByFechaSolicitudDesc(idUsuario, pageable)
                .map(this::mapToResponseDto);
    }

    private SolicitudResponseDto mapToResponseDto(Solicitud s) {
        List<AnexoResponseDto> anexosDto = s.getAnexos() == null ? Collections.emptyList() :
                s.getAnexos().stream()
                        .map(a -> AnexoResponseDto.builder()
                                .idAnexo(a.getIdAnexo())
                                .idRequisito(a.getRequisito() != null ? a.getRequisito().getIdRequisito() : null)
                                .nombreRequisito(a.getRequisito() != null ? a.getRequisito().getNombreRequisito() : "")
                                .nombreAleatorio(a.getNombreAleatorio())
                                .ruta(a.getRuta())
                                .build())
                        .toList();

        return SolicitudResponseDto.builder()
                .idSolicitud(s.getIdSolicitud())
                .numeroSolicitud(s.getNumeroSolicitud())
                .numeroCertificado(s.getNumeroCertificado())
                .estado(s.getEstado())
                .fechaSolicitud(s.getFechaSolicitud())
                .fechaDespacho(s.getFechaDespacho())
                .tipoIdentificacion(s.getTipoIdentificacion() != null ? s.getTipoIdentificacion().getNombreIdentificacion() : "")
                .identificacion(s.getIdentificacion())
                .nombreCompleto((s.getNombre() != null ? s.getNombre() : "") + " " + (s.getApellido() != null ? s.getApellido() : ""))
                .nacionalidad(s.getNacionalidad() != null ? s.getNacionalidad().getNombreNacionalidad() : "")
                .ciudad(s.getCiudad() != null ? s.getCiudad().getNombreCiudad() : "")
                .correoElectronico(s.getCorreoElectronico())
                .telefonoCelular(s.getTelefonoCelular())
                .fechaCaducidadPasaporte(s.getFechaCaducidadPasaporte())
                .institucion(s.getInstitucion() != null ? s.getInstitucion().getRazonSocial() : "")
                .sector(s.getSectorTramiteBase() != null && s.getSectorTramiteBase().getSector() != null
                        ? s.getSectorTramiteBase().getSector().getNombreSector() : "")
                .tramite(s.getSectorTramiteBase() != null && s.getSectorTramiteBase().getTramite() != null
                        ? s.getSectorTramiteBase().getTramite().getNombreTramite() : "")
                .baseLegal(s.getSectorTramiteBase() != null && s.getSectorTramiteBase().getBaseLegal() != null
                        ? s.getSectorTramiteBase().getBaseLegal().getBaseLegal() : "")
                .responsable(s.getResponsable())
                .observaciones(s.getObservaciones())
                .anexos(anexosDto)
                .build();
    }
}
