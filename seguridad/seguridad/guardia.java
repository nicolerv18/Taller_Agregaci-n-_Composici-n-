/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seguridad;

import java.util.List;

/**
 *
 * @author Niki
 */
public class guardia {
    private String nombre;
    private String numeroIdentificacion;
    private String telefono;
    private List<Servicio> Servicios;

    public guardia(String nombre, String numeroIdentificacion, String telefono, List<Servicio> Servicios) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.telefono = telefono;
        this.Servicios = Servicios;
    }
    
    public void agregarServicio( Servicio Servicio){
        this.Servicios.add(Servicio);
    }
    
    public void eliminarServicio( Servicio Servicio){
        this.Servicios.remove(Servicio);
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    
    
    
}
