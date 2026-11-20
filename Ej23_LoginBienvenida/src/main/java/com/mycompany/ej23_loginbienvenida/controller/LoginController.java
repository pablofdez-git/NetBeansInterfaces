/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ej23_loginbienvenida.controller;

import com.mycompany.ej23_loginbienvenida.model.GestionUsuarios;
import com.mycompany.ej23_loginbienvenida.view.DialogoBienvenida;
import com.mycompany.ej23_loginbienvenida.view.VentanaLogin;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Alumno
 */
public class LoginController {
    private final GestionUsuarios MODELO;
    private final VentanaLogin VISTA;

    public LoginController(GestionUsuarios modelo, VentanaLogin vista) {
        this.MODELO = modelo;
        this.VISTA = vista;
        registrarEventos();
    }
    
    public void registrarEventos(){
        this.VISTA.addEntrarListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = VISTA.getUsuario().trim();
                String password = VISTA.getContrasenia();

                if (usuario.isEmpty() || password.isEmpty()) {
                    VISTA.mostrarError("Rellena usuario y contraseña");
                } else if (MODELO.validar(usuario, password)) {
                    abrirBienvenida(usuario);
                } else {
                    VISTA.mostrarError("Usuario o contraseña incorrectos");
                    VISTA.limpiarPassword();
        }
            }
        });
    }
    private void abrirBienvenida(String usuario) {
        final DialogoBienvenida dialogo = new DialogoBienvenida(VISTA, true);
        dialogo.setNombreUsuario(usuario);
        dialogo.cerrarListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialogo.dispose();
            }
        });

        dialogo.setVisible(true);
    }
}
