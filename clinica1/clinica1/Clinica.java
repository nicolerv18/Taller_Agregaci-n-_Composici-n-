/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica1;

import java.util.ArrayList;

/**
 *
 * @author Niki
 */
public class Clinica {
    private String nombre;
    private String direccion;
    private ArrayList<Odontolgo> Odontologos;

    public Clinica(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.Odontologos= new ArrayList<>();
    }
    
    public void agregarOodontologo(Odontolgo Odontolgo){
        this.Odontologos.add(Odontolgo);
        
        
    }
    
    public void EliminarOodontologo(Odontolgo Odontolgo){
        this.Odontologos.remove(Odontolgo);
        
        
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
