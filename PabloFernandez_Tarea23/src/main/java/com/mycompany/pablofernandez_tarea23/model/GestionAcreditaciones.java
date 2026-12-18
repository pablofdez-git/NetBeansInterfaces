/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablofernandez_tarea23.model;

import java.util.*;
/**
 *
 * @author pablo
 */


public class GestionAcreditaciones {
    
    private final List<Acreditacion> acreditaciones;
    private int siguienteId;

    public GestionAcreditaciones() {
        this.acreditaciones = new ArrayList<>();
        this.siguienteId = 1;
    }
    
    public void aniadir(Acreditacion a) {
        a.setId(siguienteId);
        siguienteId++;
        acreditaciones.add(a);
    }
    
    public void actualizar(Acreditacion editada) {
        for (int i = 0; i < acreditaciones.size(); i++) {
            if (acreditaciones.get(i).getId() == editada.getId()) {
                acreditaciones.set(i, editada);
            }
        }
    }
    
    public void eliminar(int id) {
        for (int i = 0; i < acreditaciones.size(); i++) {
            if (acreditaciones.get(i).getId() == id) {
                acreditaciones.remove(i);
                break;
            }
        }
    }
    
    public Acreditacion buscarPorId(int id) {
        for (Acreditacion a : acreditaciones) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }
    
    public List<Acreditacion> filtrar(String texto) {
        String t = texto.toLowerCase();
        List<Acreditacion> resultado = new ArrayList<>();
        for (Acreditacion a : acreditaciones) {
            if (a.getNombre().toLowerCase().contains(t)
                    || a.getEmpresa().toLowerCase().contains(t)
                    || a.getCategoria().toLowerCase().contains(t)) {
                resultado.add(a);
            }
        }
        return resultado;
    }
    
    public int getTotal() {
        return acreditaciones.size();
    }
    
    public int getVips(){
        int total = 0;
        for(Acreditacion a : acreditaciones) {
            if(a.getCategoria().equals("VIP")){
                total++;
            }
        }
        return total;
    }
    
    public boolean getPrensa(){
        for(Acreditacion a : acreditaciones){
            if(a.getPrensa() == true){
                return true;
            }
        }
        return false;
    }
    
    public List<Acreditacion> getAcreditaciones() {
        return Collections.unmodifiableList(acreditaciones);
    }
}