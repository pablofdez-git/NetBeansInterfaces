/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_tarea22.model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Clase gestor para comprobar si existe el archivo y si se puede leer, leer su contenido, 
 * guardar el texto y añadir el .txt si no lo tiene
 * @author Pablo Fernandez
 */
public class GestorArchivos {
    
    //Comprueba que existe el archivo y se puede leer
    public boolean existe(File archivo) {
        return archivo != null && archivo.isFile() && archivo.canRead();
    }
    
    //Lee el archivo linea a linea y devuelve todo su contenido
    public String leer(File archivo) throws IOException {
        StringBuilder contenido = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo, StandardCharsets.UTF_8))) {
            String linea;
            boolean primeraLinea = true;
            while ((linea = br.readLine()) != null) {
                if (!primeraLinea) {
                    contenido.append("\n");
                }
                contenido.append(linea);
                primeraLinea = false;
            }
        }
        return contenido.toString();
    }
    
    //Guarda el texto en el archivo, si existe lo sobreescribe
    public void guardar(File archivo, String texto) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, StandardCharsets.UTF_8))) {
            bw.write(texto);
        }
    }
    
    //Si el nombre no termina en .txt, se la añade
    public File asegurarExtensionTxt(File archivo) {
        if(!archivo.getName().toLowerCase().endsWith(".txt")){
            return new File(archivo.getParentFile(), archivo.getName() + ".txt");
        }
    return archivo;
    }        
            
}
