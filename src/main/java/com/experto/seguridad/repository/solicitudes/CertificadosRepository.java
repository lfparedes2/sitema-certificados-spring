package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Certificados;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CertificadosRepository extends JpaRepository<Certificados, Integer> {
    Optional<Certificados> findByNumeroCertificado(String numeroCertificado);

    Optional<Certificados> findByCodigoBarras(String codigoBarras);

    List<Certificados> findByIdentificacionSolicitanteOrderByFechaEmisionDesc(String identificacionSolicitante);

    List<Certificados> findBySolicitudIdSolicitud(Integer idSolicitud);

    List<Certificados> findByEstado(String estado);

    @Query(value = "SELECT nextval('solicitudes.numero_certificado_seq')", nativeQuery = true)
    Long obtenerSiguienteNumeroCertificado();

    @Query(value = "SELECT nextval('solicitudes.numero_certificado_a_seq')", nativeQuery = true)
    Long obtenerSiguienteNumeroCertificadoA();

    @Query(value = "SELECT nextval('solicitudes.numero_certificado_e_seq')", nativeQuery = true)
    Long obtenerSiguienteNumeroCertificadoE();

    @Query(value = "SELECT nextval('solicitudes.numero_certificado_h_seq')", nativeQuery = true)
    Long obtenerSiguienteNumeroCertificadoH();

    @Query(value = "SELECT nextval('solicitudes.numero_certificado_n_seq')", nativeQuery = true)
    Long obtenerSiguienteNumeroCertificadoN();
}
