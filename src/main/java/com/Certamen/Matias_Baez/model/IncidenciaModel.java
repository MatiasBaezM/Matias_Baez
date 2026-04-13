package com.Certamen.Matias_Baez.model;

import java.util.concurrent.atomic.AtomicInteger;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IncidenciaModel {
    // Generador de ID automático
    private static final AtomicInteger count = new AtomicInteger(1);
    private int id;
    
    // Validaciones para el campo "descripcion"
    @NotBlank (message =  "Descripcion obligatoria")
    @Size(min = 10, max = 200, message = "La descripcion debe tener entre 10 y 200 caracteres")
    private String descripcion;
    
    // Validaciones para el campo "usuarioReporta"
    @NotBlank (message = "Usuario que reporta es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre del usuario debe tener entre 3 y 50 caracteres")
    private String usuarioReporta;

    //validaciones para el campo "fechaCreacion"
    @NotBlank (message = "Fecha de creación es obligatoria")
    private String fechaCreacion;
    
    
    private String estado;
    private int nivelPrioridad;
    
    public IncidenciaModel(String descripcion, String usuarioReporta, String fechaCreacion, String estado, int nivelPrioridad) {
        this.id = count.getAndIncrement(); // Asigna un ID único automáticamente
        this.descripcion = descripcion;
        this.usuarioReporta = usuarioReporta;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
        this.nivelPrioridad = nivelPrioridad;
    }
    
}
