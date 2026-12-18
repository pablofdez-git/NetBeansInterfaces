/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_exament2.controller;

import com.mycompany.pablofernandez_exament2.dto.Paciente;
import com.mycompany.pablofernandez_exament2.model.GestorPacientes;
import com.mycompany.pablofernandez_exament2.view.VentanaPrincipal;

/**
 *
 * @author Alumno
 */
public class Controlador {
    private GestorPacientes modelo;
    private VentanaPrincipal vista;

    public Controlador(GestorPacientes modelo, VentanaPrincipal vista) {
        this.modelo = modelo;
        this.vista = vista;
    }
    
    public void nuevoPaciente(Paciente p){
       
    }
    
    
}
