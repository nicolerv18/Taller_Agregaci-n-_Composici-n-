/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_automotriz;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Niki
 */
public class Mecanico {
    private String nombre;
    private String telefono;
    private List<taller> talleres;

    public Mecanico(String nombre, String telefono, List<taller> talleres) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.talleres = new ArrayList<>();
    }
    
    public void agregarTaller(taller taller){
        this.talleres.add(taller);
    }
    
    public void eliminarTaller(taller taller){
        this.talleres.remove(taller);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    
    
}
