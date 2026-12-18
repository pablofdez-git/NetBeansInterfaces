/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_tarea23.model;

/**
 *
 * @author pablo
 */
public class Acreditacion {
    
    private int id;
    private String nombre;
    private String empresa;
    private String categoria;
    private int tamanioNombre;
    //PRENSA
    private boolean prensa;

    public Acreditacion(String nombre, String empresa, String categoria, int tamanioNombre, boolean prensa) {   //PRENSA
        this.nombre = nombre;
        this.empresa = empresa;
        this.categoria = categoria;
        this.tamanioNombre = tamanioNombre;
        this.prensa = prensa;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getTamanioNombre() { return tamanioNombre; }
    public void setTamanioNombre(int tamanioNombre) { this.tamanioNombre = tamanioNombre; }
    
    //PRENSA
    public boolean getPrensa() { return prensa;}
    public void setPrensa(boolean prensa){ this.prensa = prensa;}
}