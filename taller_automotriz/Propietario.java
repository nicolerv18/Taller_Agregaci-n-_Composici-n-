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
public class Propietario {
    private String nombre;
    private String numeroIdentificacion;
    private List<Vehiculo> Vehiculos;

    public Propietario(String nombre, String numeroIdentificacion, List<Vehiculo> Vehiculos) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.Vehiculos = new ArrayList<>();
    }

    
    public void agregarVehiculo( Vehiculo Vehiculo){
        this.Vehiculos.add(Vehiculo);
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
    
    
    
}
