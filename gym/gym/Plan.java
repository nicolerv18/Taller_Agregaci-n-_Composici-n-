/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gym;

/**
 *
 * @author Niki
 */
import java.util.ArrayList;
import java.util.List;

public class Plan {

    private String nombre;
    private int duracion;
    private List<Rutina> rutinas;

    public Plan(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.rutinas = new ArrayList<>();
    }

    public void agregarRutina(String nombre, int duracion) {
        Rutina rutina = new Rutina(nombre, duracion);
        this.rutinas.add(rutina);
    }

    public void eliminarRutina(Rutina rutina) {
        this.rutinas.remove(rutina);
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    
    
}
