package com.fixnow.incidencias.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class IncidenciaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String titulo;

    @NotBlank
    private String descripcion;

    @NotBlank
    @Pattern(regexp = "ABIERTA|EN_PROCESO|RESUELTA|CERRADA", message = "Estado invalido solo acepta (ABIERTA, EN_PROCESO, RESUELTA o CERRADA).")
    private String estado;

    @NotBlank
    private String fechaRegistro;

    @NotBlank
    @Pattern(regexp = "BAJA|MEDIA|ALTA|CRITICA|", message = "Prioridad invalid solo acepta (BAJA, MEDIA, ALTA o CRITICA).")
    private String prioridad;

    public IncidenciaModel() {
    }

    public IncidenciaModel(Long id, String titulo, String descripcion, String estado, String fechaRegistro, String prioridad) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
        this.prioridad = prioridad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
}
