/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_tarea23.controller;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.pablofernandez_tarea23.dto.AcreditacionDTO;
import com.mycompany.pablofernandez_tarea23.model.Acreditacion;
import com.mycompany.pablofernandez_tarea23.model.GestionAcreditaciones;
import com.mycompany.pablofernandez_tarea23.view.DialogoDisenador;
import com.mycompany.pablofernandez_tarea23.view.VentanaPrincipal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
/**
 *
 * @author pablo
 */
public class PrincipalController {
    
    private final GestionAcreditaciones modelo;
    private final VentanaPrincipal vista;
    private List<Acreditacion> listaVisible;   // lo que se ve con el filtro actual
    private boolean hayCambios = false;

    public PrincipalController(GestionAcreditaciones modelo, VentanaPrincipal vista) {
        this.modelo = modelo;
        this.vista = vista;
        registrarEventos();
        refrescar();
    }
    
    private void registrarEventos() {
        
        // Botón Nueva
        vista.addNuevaListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nueva();
            }
        });
        
        // Botón Editar
        vista.addEditarListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editar();
            }
        });
        
        // Doble clic en la lista
        vista.addListaRatonListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    editar();
                }
            }
        });
        
        // Botón Eliminar
        vista.addEliminarListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminar();
            }
        });
        
        vista.addDuplicarListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                duplicar();
            }
            
        });
        
        // Buscador: filtra al escribir o borrar
        vista.addBuscadorListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { refrescar(); }
            @Override
            public void removeUpdate(DocumentEvent e) { refrescar(); }
            @Override
            public void changedUpdate(DocumentEvent e) { refrescar(); }
        });
        
        // Cambio de tema
        vista.addModoOscuroListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (vista.isModoOscuro()) {
                    FlatDarkLaf.setup();
                    vista.setTextoBotonTema("Modo Claro");
                } else {
                    FlatLightLaf.setup();
                    vista.setTextoBotonTema("Modo Oscuro");
                }
                vista.refrescarTema();
            }
        });
        
        // Cierre con la X
        vista.addCerrarVentanaListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (!hayCambios || vista.confirmar("Has hecho cambios en esta sesión. ¿Seguro que quieres salir?")) {
                    vista.dispose();
                }
            }
        });
    }
    
    private void refrescar() {
        listaVisible = modelo.filtrar(vista.getTextoFiltro());
        vista.refrescarLista(listaVisible);
        vista.setTotal(modelo.getTotal(), modelo.getVips());   // siempre el total global
    }
    
    private void nueva() {
        DisenadorController ctrl = new DisenadorController(new DialogoDisenador(vista, true), null);
        AcreditacionDTO dto = ctrl.mostrar();
        if (dto != null) {
            modelo.aniadir(new Acreditacion(dto.getNombre(), dto.getEmpresa(), dto.getCategoria(), dto.getTamanioNombre(), dto.getPrensa()));       //PRENSA
            hayCambios = true;
            refrescar();
        }
    }
    
    private void editar() {
        int indice = vista.getIndiceSeleccionado();
        if (indice == -1) {
            vista.mostrarAviso("Selecciona una acreditación para editarla.");
        } else {
            Acreditacion a = listaVisible.get(indice);
            AcreditacionDTO inicial = new AcreditacionDTO(a.getId(), a.getNombre(), a.getEmpresa(), a.getCategoria(), a.getTamanioNombre(), a.getPrensa());     //PRENSA
            
            DisenadorController ctrl = new DisenadorController(new DialogoDisenador(vista, true), inicial);
            AcreditacionDTO dto = ctrl.mostrar();
            if (dto != null) {
                Acreditacion editada = new Acreditacion(dto.getNombre(), dto.getEmpresa(), dto.getCategoria(), dto.getTamanioNombre(), dto.getPrensa());    //PRENSA
                editada.setId(dto.getId());   // conserva el id original
                modelo.actualizar(editada);
                hayCambios = true;
                refrescar();
            }
        }
    }
    
    private void eliminar() {
        int indice = vista.getIndiceSeleccionado();
        if (indice == -1) {
            vista.mostrarAviso("Selecciona una acreditación para eliminarla.");
        } else if (vista.confirmar("¿Seguro que quieres eliminar esta acreditación?")) {
            modelo.eliminar(listaVisible.get(indice).getId());
            hayCambios = true;
            refrescar();
        }
    }
    
    private void duplicar(){
        int indice = vista.getIndiceSeleccionado();
        if(indice == -1){
            vista.mostrarAviso("Selecciona una acreditación para duplicarla.");
        }else{
            Acreditacion a = listaVisible.get(indice);
            modelo.aniadir(new Acreditacion(a.getNombre() + " (copia)", a.getEmpresa(), a.getCategoria(), a.getTamanioNombre(), a.getPrensa()));        //PRENSA
            hayCambios = true;
            refrescar();
            
        }
    }
}