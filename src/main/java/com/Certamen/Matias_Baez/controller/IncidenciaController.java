package com.Certamen.Matias_Baez.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Certamen.Matias_Baez.model.IncidenciaModel;
import com.Certamen.Matias_Baez.service.IncidenciaService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("api/v1/incidencias")
public class IncidenciaController {
    @Autowired
    private IncidenciaService incidenciaService;
    
    //crear nuevas incidencias
    @PostMapping
    public ResponseEntity<?> postIncidencia(@Valid @RequestBody IncidenciaModel incidencia){

        IncidenciaModel i = incidenciaService.create(incidencia);
        if(i!=null){
            return ResponseEntity.status(HttpStatus.CREATED).body(i);
        }
        return ResponseEntity.badRequest().body("Datos Invalidos");
    }
    
    @GetMapping
    public ResponseEntity<?> getIncidencias(){
        List<IncidenciaModel> lista= incidenciaService.readAll();

        if (lista.isEmpty()) {
            return ResponseEntity
                .status(404)
                .body("Recursos no encotrnados");
        }
        return ResponseEntity.ok(lista);
    }

    //consultar porid
    @GetMapping("/{id}")
    public ResponseEntity<?> getIncidenciaById(@PathVariable int id){
        IncidenciaModel i = incidenciaService.readById(id);
        if(i!=null){
            return ResponseEntity.ok(i);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Incidencia no encontrada");
    }

    //actualizar informacion de una incidencia
    @PostMapping("/{id}")
    public ResponseEntity<?> updateIncidencia(@PathVariable int id, @Valid @RequestBody IncidenciaModel incidencia){
        IncidenciaModel i = incidenciaService.update(id, incidencia);
        if(i!=null){
            return ResponseEntity.ok(i);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Incidencia no encontrada");
    }


    //eliminar una incidencia por id
    @GetMapping("/delete/{id}")
    public ResponseEntity<?> deleteIncidencia(@PathVariable int id){
        boolean eliminado = incidenciaService.delete(id);
        if(eliminado){
            return ResponseEntity.ok().body("Incidencia eliminada");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Incidencia no encontrada");
    }

    //buscar por prioridad
    @GetMapping("/prioridad/{nivel_prioridad}")
    public ResponseEntity<?> getIncidenciasByPriority(@PathVariable int nivel){
        List<IncidenciaModel> lista = incidenciaService.findByPriority(nivel);
        if(lista.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontraron incidencias con esa prioridad");
        }
        return ResponseEntity.ok(lista);
    }


    @GetMapping("seed")
    public String seed(){
        incidenciaService.seed();
        return "Personas creadas";
    }
    
}
