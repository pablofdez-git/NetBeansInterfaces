/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_tarea23.dto;

/**
 *
 * @author pablo
 */
public class AcreditacionDTO {
    
    private final int id;
    private final String nombre;
    private final String empresa;
    private final String categoria;
    private final int tamanioNombre;
    //PRENSA
    private final boolean prensa;

    public AcreditacionDTO(int id, String nombre, String empresa, String categoria, int tamanioNombre, boolean prensa) {    //PRENSA
        this.id = id;
        this.nombre = nombre;
        this.empresa = empresa;
        this.categoria = categoria;
        this.tamanioNombre = tamanioNombre;
        this.prensa = prensa;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmpresa() { return empresa; }
    public String getCategoria() { return categoria; }
    public int getTamanioNombre() { return tamanioNombre; }
    public boolean getPrensa() { return prensa; }                       //PRENSA
}