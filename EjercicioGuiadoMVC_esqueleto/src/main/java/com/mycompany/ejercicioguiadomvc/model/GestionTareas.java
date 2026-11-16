/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicioguiadomvc.model;

import java.util.*;

/**
 * Gestiona la colección de tareas en memoria.
 * REGLA MVC: Clase instanciable (sin 'static') que protege su estado interno.
 */
public class GestionTareas {
    
    private final List<Tarea> tareas;

    public GestionTareas() {
        this.tareas = new ArrayList<>();
    }
    
    public void aniadirTarea(String nuevaTarea){
        tareas.add(new Tarea(nuevaTarea));
    }
    
    public void eliminarTarea(int index){
        if(validarRango(index)){
            tareas.remove(index);
        }
    }
    
    public void marcarTareaCompletada(int index){
        if(validarRango(index)){
            tareas.get(index).markdone();
        }
    }
    
    public boolean validarRango(int index){
        boolean valido = false;
        if(index >= 0 && index < tareas.size()){
            valido = true;
        }
        return valido;
    }
    
    public List<Tarea> getTareas(){
       return Collections.unmodifiableList(tareas);
    }
    
}
