/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicioguiadomvc.model;

/**
 * Representa una tarea individual.
 * REGLA MVC: Es un POJO puro. Solo guarda el estado de los datos,
 * sin incluir corchetes ni símbolos visuales en su interior.
 */
public class Tarea {
    
    private String textoTarea;
    private boolean done;

    public Tarea(String textoTarea) {
        this.textoTarea = textoTarea;
        this.done = false;
    }

    public String getText() {
        return textoTarea;
    }

    public boolean isDone() {
        return done;
    }

    public void markdone() {
        this.done = true;
    }

    @Override
    public String toString() {
        return textoTarea;
    }

}
