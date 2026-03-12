/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_automotriz;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Niki
 */
public class servicio {
    private String tipo;
    private LocalDate fecha;
    private List<Trabajo> trabajos;

    public servicio(String tipo, LocalDate fecha) {
        this.tipo = tipo;
        this.fecha = fecha;
        this.trabajos = new ArrayList<>();
    }
    
     public void agregartrabajo(String nombre, double costo) {
         Trabajo trabajo1 = new Trabajo(nombre, costo);
         trabajos.add(trabajo1);
    }
    
    public void eliminarTrabajo( Trabajo trabajo){
        this.trabajos.remove(trabajo);
    }
    
    
    
    

    

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    
    
    
}
