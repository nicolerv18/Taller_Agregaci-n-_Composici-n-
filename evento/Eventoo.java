/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.evento;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Niki
 */
public class Eventoo {
    private String nombre;
    private LocalDate fecha;
    private String lugar;
    private List<Proveedor> Proveedores;
    private List<cliente> clientes;
    private List<actividad> actividades;
    
    public Eventoo(String nombre, LocalDate fecha, String lugar) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.lugar = lugar;
        this.Proveedores = new ArrayList<>();
        this.actividades = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }
    
    public void agregarProveedor (Proveedor Proveedor){
        this.Proveedores.add(Proveedor);

    }
    public void eliminarProveedor (Proveedor Proveedor){
        this.Proveedores.remove(Proveedor);

    }
    
    public void agregarActividad(int horaInicio, LocalTime duracion, String responsable ) {
        actividad Actividad1 =new actividad(horaInicio, duracion , responsable);
        actividades.add(Actividad1);
       
       
    }
      public void eliminarActividades( actividad actividad){
        this.actividades.remove(actividad);
        
    }
    
     public void agregarCliente(cliente cliente){
         this.clientes.add(cliente);
     }
    
     
     public void eliminarCliente(cliente cliente){
         this.clientes.remove(cliente);
     }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }
    


    
    
    
}
