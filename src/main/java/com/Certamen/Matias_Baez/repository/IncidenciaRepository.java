package com.Certamen.Matias_Baez.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.Certamen.Matias_Baez.model.IncidenciaModel;

@Repository


public class IncidenciaRepository {

    List<IncidenciaModel> incidencias = new ArrayList<>();
    
    public IncidenciaModel agregar(IncidenciaModel incidencia){
        incidencias.add(incidencia);
        return incidencia;
    }

    public List<IncidenciaModel> leerTodas(){
        return incidencias;
    }
    
    //ejemplo de datos para probar la aplicación
    public void seed(){
        // Incidencia Crítica
    incidencias.add(new IncidenciaModel(
        "Fallo total en el servidor de base de datos", 
        "admin_sistemas", 
        "2026-04-10", 
        "ABIERTO", 
        5
    ));

    // Incidencia de Usuario
    incidencias.add(new IncidenciaModel(
        "El usuario no puede restablecer su contraseña", 
        "soporte_l1", 
        "2026-04-12", 
        "EN PROCESO", 
        3
    ));

    // Incidencia Menor
    incidencias.add(new IncidenciaModel(
        "Error tipográfico en el banner principal", 
        "marketing_user", 
        "2026-04-13", 
        "RESUELTO", 
        1
    ));

    // Incidencia de Seguridad
    incidencias.add(new IncidenciaModel(
        "Intento de acceso no autorizado detectado en firewall", 
        "security_bot", 
        "2026-04-13", 
        "ABIERTO", 
        4
    ));
    }



    public IncidenciaModel incidenciaPorId (int id) {
        for (IncidenciaModel incidencia : incidencias) {
            if (incidencia.getId() == id) {
                return incidencia;
            }
        }
        return null; // Retorna null si no se encuentra la incidencia
    }   


        public boolean eliminar(int id) {
        // Retorna true si se eliminó, false si no existía el id
        return incidencias.removeIf(incidencia -> incidencia.getId() == id);
    }

    public IncidenciaModel actualizar(int id, IncidenciaModel datosNuevos) {
        for (int i = 0; i < incidencias.size(); i++) {
            if (incidencias.get(i).getId() == id) {
                // Mantener el ID original pero actualizar el resto
                datosNuevos.setId(id);
                incidencias.set(i, datosNuevos);
                return datosNuevos;
            }
        }
        return null;
    }

    public List<IncidenciaModel> buscarPorPrioridad(int prioridad) {
        List<IncidenciaModel> filtradas = new ArrayList<>();
        for (IncidenciaModel i : incidencias) {
            if (i.getNivelPrioridad() == prioridad) {
                filtradas.add(i);
            }
        }
        return filtradas;
    }





}
