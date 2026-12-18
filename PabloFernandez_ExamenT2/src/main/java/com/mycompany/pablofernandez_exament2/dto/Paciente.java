/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_exament2.dto;

/**
 *
 * @author Alumno
 */
public class Paciente {
    private String idCama;
    private String nombre;
    private String servicio;
    private int gravedad;
    private String alimento;
    private String estado;

    public Paciente(String idCama, String nombre, String servicio, int gravedad, String alimento, String estado) {
        this.idCama = idCama;
        this.nombre = nombre;
        this.servicio = servicio;
        this.gravedad = gravedad;
        this.alimento = alimento;
        this.estado = estado;
    }

    public String getIdCama() {
        return idCama;
    }

    public void setIdCama(String idCama) {
        this.idCama = idCama;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public int getGravedad() {
        return gravedad;
    }

    public void setGravedad(int gravedad) {
        this.gravedad = gravedad;
    }

    public String getAlimento() {
        return alimento;
    }

    public void setAlimento(String alimento) {
        this.alimento = alimento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
}
