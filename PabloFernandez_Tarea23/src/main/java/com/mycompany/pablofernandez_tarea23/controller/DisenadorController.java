/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_tarea23.controller;
import com.mycompany.pablofernandez_tarea23.dto.AcreditacionDTO;
import com.mycompany.pablofernandez_tarea23.view.DialogoDisenador;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author pablo
 */
public class DisenadorController {
    
    private final DialogoDisenador dialogo;
    private AcreditacionDTO resultado = null;   // null = cancelado

    public DisenadorController(DialogoDisenador dialogo, AcreditacionDTO datosIniciales) {
        this.dialogo = dialogo;
        if (datosIniciales != null) {
            dialogo.setDatos(datosIniciales);   // modo edición: precarga
        }
        registrarEventos();
    }
    
    // Muestra el diálogo (se bloquea hasta que se cierra) y devuelve el resultado
    public AcreditacionDTO mostrar() {
        dialogo.setVisible(true);
        return resultado;
    }
    
    private void registrarEventos() {
        
        // Cambios de texto en Nombre
        dialogo.addNombreTextoListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { cambioNombre(); }
            @Override
            public void removeUpdate(DocumentEvent e) { cambioNombre(); }
            @Override
            public void changedUpdate(DocumentEvent e) { cambioNombre(); }
        });
        
        // Cambios de texto en Empresa
        dialogo.addEmpresaTextoListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { cambioEmpresa(); }
            @Override
            public void removeUpdate(DocumentEvent e) { cambioEmpresa(); }
            @Override
            public void changedUpdate(DocumentEvent e) { cambioEmpresa(); }
        });
        
        // Foco en Nombre: ayuda y validación al salir
        dialogo.addNombreFocoListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                dialogo.setAyuda("Escribe el nombre y apellidos del asistente.");
            }
            @Override
            public void focusLost(FocusEvent e) {
                dialogo.restaurarAyuda();
                if (dialogo.getNombre().trim().isEmpty()) {
                    dialogo.setErrorNombre(true);
                }
            }
        });
        
        // Foco en Empresa: ayuda y validación al salir
        dialogo.addEmpresaFocoListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                dialogo.setAyuda("Escribe la empresa o institución a la que pertenece.");
            }
            @Override
            public void focusLost(FocusEvent e) {
                dialogo.restaurarAyuda();
                if (dialogo.getEmpresa().trim().isEmpty()) {
                    dialogo.setErrorEmpresa(true);
                }
            }
        });
        
        // Cambio de categoría
        dialogo.addCategoriaListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialogo.actualizarVistaPrevia();
            }
        });
        
        // Cambio de tamaño
        dialogo.addTamanioListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                dialogo.actualizarVistaPrevia();
            }
        });
        
        // Ratón sobre la tarjeta: resaltar
        dialogo.addTarjetaRatonListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                dialogo.setTarjetaResaltada(true);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                dialogo.setTarjetaResaltada(false);
            }
        });
        
        // Cancelar
        dialogo.addCancelarListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialogo.cerrar();
            }
        });
        
        // Confirmar Pase
        dialogo.addConfirmarListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean nombreOk = !dialogo.getNombre().trim().isEmpty();
                boolean empresaOk = !dialogo.getEmpresa().trim().isEmpty();
                dialogo.setErrorNombre(!nombreOk);
                dialogo.setErrorEmpresa(!empresaOk);
                
                if (nombreOk && empresaOk) {
                    resultado = dialogo.getDatos();
                    dialogo.cerrar();
                } else {
                    dialogo.mostrarError("El nombre y la empresa son obligatorios.");
                }
            }
        });
    }
    
    private void cambioNombre() {
        dialogo.actualizarVistaPrevia();
        if (!dialogo.getNombre().trim().isEmpty()) {
            dialogo.setErrorNombre(false);
        }
    }
    
    private void cambioEmpresa() {
        dialogo.actualizarVistaPrevia();
        if (!dialogo.getEmpresa().trim().isEmpty()) {
            dialogo.setErrorEmpresa(false);
        }
    }
}
