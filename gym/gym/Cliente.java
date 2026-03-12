/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gym;

/**
 *
 * @author Niki
 */
import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nombre;
    private String numeroIdentificacion;
    private double peso;
    private double altura;
    private List<Plan> planes;

    public Cliente(String nombre, String numeroIdentificacion, double peso, double altura) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.peso = peso;
        this.altura = altura;
        this.planes = new ArrayList<>();
    }

    public void agregarPlan(Plan plan) {
      this.planes.add(plan);
       
    }

    public void eliminarPlan(Plan plan) {
        this.planes.remove(plan);
    }

    public String getNombre() {
        return this.nombre;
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

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    
    
}
