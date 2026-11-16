/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicioguiadomvc.controller;

import com.mycompany.ejercicioguiadomvc.model.GestionTareas;
import com.mycompany.ejercicioguiadomvc.view.VistaTareas;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/**
 * Coordina las acciones del usuario entre VistaTareas y GestionTareas.
 * REGLA MVC: No manipula componentes Swing directamente (ni JList ni JTextField),
 * solo invoca los métodos públicos de alto nivel ofrecidos por la Vista.
 */
public class TareaController {
    private final GestionTareas modelo;
    private final VistaTareas vista;

    public TareaController(GestionTareas modelo, VistaTareas vista) {
        this.modelo = modelo;
        this.vista = vista;
        
        registrarEventos();
    }
    private void registrarEventos(){
        this.vista.addAniadirListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                String texto = vista.getNuevoTextoTarea().trim();
                if(!texto.isEmpty()){
                    modelo.aniadirTarea(texto);
                    vista.limpiarCampoTexto();
                    vista.refrescarLista(modelo.getTareas());
                }
            }
        });
        
        this.vista.addBorrarListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                int indice = vista.getIndiceSeleccionado();
                if(indice != -1){
                    modelo.eliminarTarea(indice);
                    vista.refrescarLista(modelo.getTareas());
                }
            }
        });
        
        this.vista.addCompletadaListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                int index = vista.getIndiceSeleccionado();
                if(index != -1){
                    modelo.marcarTareaCompletada(index);
                    vista.refrescarLista(modelo.getTareas());
                }
            }
        });
    }
}
