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

public class Rutina {

    private String nombre;
    private int duracion;
    private List<Ejercicio> ejercicios;

    public Rutina(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.ejercicios = new ArrayList<>();
    }

    public void agregarEjercicio(String nombre, String musculo) {
        Ejercicio ejercicio= new Ejercicio(nombre, musculo);
        this.ejercicios.add(ejercicio);
    }

    public void eliminarEjercicio(Ejercicio ejercicio) {
        this.ejercicios.remove(ejercicio);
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
