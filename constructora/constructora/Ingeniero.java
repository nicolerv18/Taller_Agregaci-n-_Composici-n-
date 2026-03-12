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

public class Ingeniero {

    private String nombre;
    private String numeroIdentificacion;
    private double sueldo;
    private List<Proyecto> proyectos;

    public Ingeniero(String nombre, String numeroIdentificacion, double sueldo) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.sueldo = sueldo;
        this.proyectos = new ArrayList<>();
    }

    public void agregarProyecto(Proyecto proyecto) {
        
            this.proyectos.add(proyecto);
        
    }

    public void eliminarProyecto(Proyecto proyecto) {
       this.proyectos.remove(proyecto);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

   
}
