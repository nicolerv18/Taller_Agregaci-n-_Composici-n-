/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streaming;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Niki
 */
public class PlanSuscripcion {
    private String nombre;
    private double precio;
    private String beneficios;
    private List<Usuario> Usuarios;

    public PlanSuscripcion(String nombre, double precio, String beneficios, List<Usuario> Usuarios) {
        this.nombre = nombre;
        this.precio = precio;
        this.beneficios = beneficios;
        this.Usuarios = new ArrayList<>();
    }
    
    public void agregarUsuario( Usuario Usuario){
        this.Usuarios.add(Usuario);
    }
    
     public void eliminarUsuario( Usuario Usuario){
        this.Usuarios.remove(Usuario);
    }
    
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }
    
    
    
    
    
    
}
