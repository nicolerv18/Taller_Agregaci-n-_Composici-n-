/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.constructora;

/**
 *
 * @author Niki
 */
import java.util.ArrayList;
import java.util.List;

public class Proyecto {

    private String nombre;
    private String ubicacion;
    private double presupuesto;
    private List<Etapa> etapas;
    private List<Ingeniero> ingenieros;

    public Proyecto(String nombre, String ubicacion, double presupuesto) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.presupuesto = presupuesto;
        this.etapas = new ArrayList<>();
        this.ingenieros = new ArrayList<>();
    }

    public void agregarEtapa(String nombre, String estado) {
        etapas.add(new Etapa(nombre, estado));
    }

    public void eliminarEtapa(Etapa etapa) {
        etapas.remove(etapa);
    }


    public void agregarIngeniero(Ingeniero ingeniero) {
          this.ingenieros.add(ingeniero);
        
    }

    public void eliminarIngeniero(Ingeniero ingeniero) {
        this.ingenieros.remove(ingeniero);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public List<Etapa> getEtapas() {
        return etapas;
    }

    public void setEtapas(List<Etapa> etapas) {
        this.etapas = etapas;
    }

  
}
