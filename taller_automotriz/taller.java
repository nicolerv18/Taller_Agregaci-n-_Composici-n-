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
public class taller {
    private String nombre;
    private String direccion;
    private List<Mecanico> mecanicos;

    public taller(String nombre, String direccion, List<Mecanico> mecanicos) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.mecanicos = new ArrayList <>();
    }

    
    public void agregarMecanico( Mecanico Mecanico){
        this.mecanicos.add(Mecanico);
    }
    
    public void eliminarMecanico( Mecanico Mecanico){
        this.mecanicos.remove(Mecanico);
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    
    
}
