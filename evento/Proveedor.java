/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.evento;

import java.util.ArrayList;

/**
 *
 * @author Niki
 */
public class Proveedor {
    private String tipoProveedor;
    private String telefono;
    private String direccion;
    private ArrayList<Eventoo> Eventos;

    public Proveedor(String tipoProveedor, String telefono, String direccion, ArrayList<Eventoo> Eventos) {
        this.tipoProveedor = tipoProveedor;
        this.telefono = telefono;
        this.direccion = direccion;
        this.Eventos =  new ArrayList<>();
    }
    
    
    public void agregarEventos(Eventoo Eventoo){
        this.Eventos.add(Eventoo);
    }
    
     public void eliminarEventos(Eventoo Eventoo){
        this.Eventos.remove(Eventoo);
    }

    public String getTipoProveedor() {
        return tipoProveedor;
    }

    public void setTipoProveedor(String tipoProveedor) {
        this.tipoProveedor = tipoProveedor;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
     
    
}
