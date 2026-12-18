/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_exament2.model;

import com.mycompany.pablofernandez_exament2.dto.Paciente;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Alumno
 */
public class GestorPacientes {
    
    private List<Paciente> pacientes;

    public GestorPacientes() {
        this.pacientes = new ArrayList<>();
    }
    
    public void aniadir(Paciente p){
        pacientes.add(p);
    }
    
    public void eliminar(int index){
        if(index > 0 && index < pacientes.size()){
            pacientes.remove(index);
        }
    }
    
    public void alta(Paciente p){
        if(p.getEstado().equals("Ingresado")){
            p.setEstado("Alta Medica");
        }
    }
    
    public List<Paciente> listaPacientes(){
        return pacientes;
    }
    
    
    
}
