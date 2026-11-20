/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ej23_loginbienvenida.model;

import com.mycompany.ej23_loginbienvenida.dto.Usuario;
import java.util.*;

/**
 * Gestiona los usuarios registrados y valida las credenciales
 * @author Alumno
 */
public class GestionUsuarios {
    private final List<Usuario> usuarios;

    public GestionUsuarios() {
        this.usuarios = new ArrayList<>();
        usuarios.add(new Usuario("admin", "1234"));
        usuarios.add(new Usuario("pablo", "dam2"));
    }
    
    public boolean validar(String nombre, String contrasenia){
        boolean valido = false;
        for(Usuario u : usuarios){
            if(u.getNombre().equals(nombre) && u.getContrasenia().equals(contrasenia)){
                valido = true;
            }
        }
        return valido;
    }
    
}
