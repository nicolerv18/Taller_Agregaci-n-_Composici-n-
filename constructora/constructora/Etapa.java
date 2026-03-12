/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.constructora;

/**
 *
 * @author Niki
 */
import java.util.ArrayList;
import java.util.List;

public class Etapa {

    private String nombre;
    private String estado;
    private List<Actividad> actividades;

    public Etapa(String nombre, String estado) {
        this.nombre = nombre;
        this.estado = estado;
        this.actividades = new ArrayList<>();
    }

  
    public void agregarActividad(String nombre, int duracion) {
        Actividad actividad = new Actividad (nombre, duracion);
        this.actividades.add(actividad);
    }

    public void eliminarActividad(Actividad actividad) {
        this.actividades.remove(actividad);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Actividad> getActividades() {
        return actividades;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    

}
