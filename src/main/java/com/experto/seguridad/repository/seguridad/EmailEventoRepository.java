package com.experto.seguridad.repository.seguridad;

import com.experto.seguridad.model.seguridad.EmailEvento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmailEventoRepository extends JpaRepository<EmailEvento, Integer> {

    Optional<EmailEvento> findByCodigoAndEstado(String codigo, String estado);
}