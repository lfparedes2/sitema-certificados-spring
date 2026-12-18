package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Solicitud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface SolicitudRepository extends JpaRepository<Solicitud, Integer> {
    Optional<Solicitud> findByNumeroSolicitud(String numeroSolicitud);

    Optional<Solicitud> findByNumeroCertificado(String numeroCertificado);

    List<Solicitud> findByIdentificacionOrderByFechaSolicitudDesc(String identificacion);

    List<Solicitud> findByIdUsuarioOrderByFechaSolicitudDesc(Long idUsuario);

    List<Solicitud> findByEstadoOrderByFechaSolicitudDesc(String estado);

    List<Solicitud> findByInstitucionIdInstitucionAndEstado(Integer idInstitucion, String estado);

    @Query(value = "SELECT nextval('solicitudes.numero_solicitud_seq')", nativeQuery = true)
    Long obtenerSiguienteNumeroSolicitud();

    Page<Solicitud> findByIdUsuarioOrderByFechaSolicitudDesc(Long idUsuario, Pageable pageable);
}
