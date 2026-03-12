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
public class compañia {
    private String nombre;
    private String direccion;
    private List<Servicio> servicios;

    public compañia(String nombre, String direccion, List<Servicio> servicios) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.servicios = servicios;
    }
    
    public void agregarServicio( Servicio Servicio){
        this.servicios.add(Servicio);
    }
    
    public void  eliminarServicio( Servicio Servicio){
        this.servicios.remove(Servicio);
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
