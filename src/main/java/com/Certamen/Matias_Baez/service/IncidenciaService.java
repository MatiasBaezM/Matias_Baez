package com.Certamen.Matias_Baez.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Certamen.Matias_Baez.model.IncidenciaModel;
import com.Certamen.Matias_Baez.repository.IncidenciaRepository;

@Service
public class IncidenciaService {
    
    @Autowired
    private IncidenciaRepository incidenciaRepository;

    // Método para crear una nueva incidencia
    public IncidenciaModel create(IncidenciaModel incidencia){
        return incidenciaRepository.agregar(incidencia);
    }

    // Método para leer todas las incidencias
    public List<IncidenciaModel> readAll(){
        return incidenciaRepository.leerTodas();
    }
    
    //método para cargar datos de prueba
    public void seed(){
        incidenciaRepository.seed();
    }
    
    // Método para leer una incidencia por su ID
    public IncidenciaModel readById(int id){
        return incidenciaRepository.incidenciaPorId(id);
    }

    // Método para actualizar una incidencia existente
    public IncidenciaModel update(int id, IncidenciaModel incidenciaActualizada){
        return incidenciaRepository.actualizar(id, incidenciaActualizada);
    }

    // Método para eliminar una incidencia por su ID
    public boolean delete(int id){
        return incidenciaRepository.eliminar(id);
    }

    //operacion de busqueda por reelevancia
    public List<IncidenciaModel> findByPriority(int prioridad) {
        return incidenciaRepository.buscarPorPrioridad(prioridad);
    }


}
