package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.Requisitos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequisitosRepository extends JpaRepository<Requisitos, Integer> {
    List<Requisitos> findByEstado(String estado);

    List<Requisitos> findByTipoAndEstado(String tipo, String estado);
}
