package com.fixnow.incidencias.repository;

import com.fixnow.incidencias.model.IncidenciaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IncidenciaRepository extends JpaRepository<IncidenciaModel, Long> {
    List<IncidenciaModel> findByEstado(String estado);
}
