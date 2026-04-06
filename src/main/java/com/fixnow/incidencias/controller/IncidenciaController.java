package com.fixnow.incidencias.controller;
import com.fixnow.incidencias.model.IncidenciaModel;
import com.fixnow.incidencias.service.IncidenciaService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.;

import java.util.List;
@RestController
@RequestMapping("/api/v1/incidencias")
public class IncidenciaController {
    public final IncidenciaService incidenciaService;

    public IncidenciaController(IncidenciaService incidenciaService) {
        this.incidenciaService = incidenciaService;
    }

    @GetMapping
    public List<IncidenciaModel> listar(){
        return incidenciaService.listar();
    }

    @GetMapping("/{id}")
    public IncidenciaModel buscarPorId(@PathVariable Long id){
        return incidenciaService.buscarPorId(id);
    }

    @GetMapping
    public IncidenciaModel guardar(@Valid @RequestBody IncidenciaModel incidenciaModel){
        return incidenciaService.guardar(incidenciaModel);
    }

    @PutMapping("/{id}")
    public IncidenciaModel actualizar(@PathVariable Long id, @Valid @RequestBody IncidenciaModel incidenciaModel){
        return incidenciaService.actualizar(id, incidenciaModel);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
         return incidenciaService
    }
}
