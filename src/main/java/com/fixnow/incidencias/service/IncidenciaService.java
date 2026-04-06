package com.fixnow.incidencias.service;

import com.fixnow.incidencias.model.IncidenciaModel;
import com.fixnow.incidencias.repository.IncidenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IncidenciaService {
    private final IncidenciaRepository incidenciaRepository;

    public IncidenciaService(IncidenciaRepository incidenciaRepository) {
        this.incidenciaRepository = incidenciaRepository;
    }

    public List<IncidenciaModel>listar(){
        return incidenciaRepository.findAll();
    }

    public IncidenciaModel buscarPorId(Long Id){
        Optional<IncidenciaModel> incidenciaModel = incidenciaRepository.findById(Id);
        return incidenciaModel.orElse(null);
    }

    public IncidenciaModel guardar (IncidenciaModel incidenciaModel){
        return incidenciaRepository.save(incidenciaModel);
    }

    public boolean existePorId(Long id){
        return incidenciaRepository.existsById(id);
    }

    public IncidenciaModel actualizar(Long id, IncidenciaModel nuevo IncidenciaModel){

    }
}
