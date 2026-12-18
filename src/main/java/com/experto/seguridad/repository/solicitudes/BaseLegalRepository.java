package com.experto.seguridad.repository.solicitudes;

import com.experto.seguridad.model.solicitudes.BaseLegal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BaseLegalRepository extends JpaRepository<BaseLegal, Integer> {
    List<BaseLegal> findByBaseLegalContainingIgnoreCase(String baseLegal);
}
