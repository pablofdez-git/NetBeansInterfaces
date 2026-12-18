/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_tarea22.controller;

import com.mycompany.pablofernandez_tarea22.model.ContadorTexto;
import com.mycompany.pablofernandez_tarea22.model.GestorArchivos;
import com.mycompany.pablofernandez_tarea22.view.VentanaEditor;
import java.io.File;
import java.io.IOException;

/**
 *
 * @author Pablo Fernandez
 */
public class EditorController {
    private final GestorArchivos gestorArchivos;
    private final ContadorTexto contador;
    private final VentanaEditor vista;
    private File archivoActual = null;

    public EditorController(GestorArchivos gestorArchivos, ContadorTexto contador, VentanaEditor vista) {
        this.gestorArchivos = gestorArchivos;
        this.contador = contador;
        this.vista = vista;
        
        vista.setTitulo("Sin Titulo");
        
        vista.addAbrirListener(e -> abrir());
        vista.addGuardarListener(e -> guardar());
        vista.addGuardarComoListener(e -> guardarComo());
    }
    
    private void abrir(){
        File archivo = vista.elegirArchivoAbrir();
        if(archivo == null){
            return;
        }
        if(!gestorArchivos.existe(archivo)){
            vista.mostrarError("El archivo no se puede leer");
            return;
        }
        try{
            vista.setTexto(gestorArchivos.leer(archivo));
            archivoActual = archivo;
            vista.setTitulo(archivo.getName());
        } catch (IOException ex) {
            vista.mostrarError("Error al leer el archivo: " + ex.getMessage());
        }
    }
    
    private void guardar(){
        if(archivoActual == null){
            guardarComo();
            return;
        }
        try {
            gestorArchivos.guardar(archivoActual, vista.getTexto());
            vista.setTitulo(archivoActual.getName());
        } catch (IOException ex) {
            vista.mostrarError("Error al guardar el archivo: " + ex.getMessage());
        }
        
    }
    private void guardarComo() {
        File archivo = vista.elegirArchivoGuardar();
        if (archivo == null) {
            return;
        }

        archivo = gestorArchivos.asegurarExtensionTxt(archivo);

        if (archivo.exists() && !vista.confirmar("El archivo ya existe. ¿Quieres sobrescribirlo?")) {
            return;
        }

        archivoActual = archivo;
        guardar();
    }

    
}
