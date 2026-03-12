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
public class Odontolgo {
    private String nombre;
    private String especialidad;
    private String numeroTarjeta;
    private ArrayList<Tratamiento> Tratamientos;

    public Odontolgo(String nombre, String especialidad, String numeroTarjeta) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.numeroTarjeta = numeroTarjeta;
        this.Tratamientos= new ArrayList<>();
    }

  public void agregarTratamiento (Tratamiento Tratamiento){
      this.Tratamientos.add(Tratamiento);
  }
      public void eliminarTratamiento (Tratamiento Tratamiento){
      this.Tratamientos.remove(Tratamiento);
  }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

      
}
