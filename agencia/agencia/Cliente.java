/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agencia;

/**
 *
 * @author Niki
 */
import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nombre;
    private String telefono;
    private String numeroIdentificacion;
    private List<Viaje> viajes;

    public Cliente(String nombre, String telefono, String numeroIdentificacion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.numeroIdentificacion = numeroIdentificacion;
        this.viajes = new ArrayList<>();
    }

    public void agregarViaje(Viaje viaje) {
        if (!this.viajes.contains(viaje)) {
            this.viajes.add(viaje);
        }
    }

    public void eliminarViaje(Viaje viaje) {
        this.viajes.remove(viaje);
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

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }
    
    


}
