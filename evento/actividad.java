/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.evento;

import java.time.LocalTime;

/**
 *
 * @author Niki
 */
public class actividad {
    private int horaInicio;
    private LocalTime duracion;
    private String responsable;

    public actividad(int horaInicio, LocalTime duracion, String responsable ) {
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.responsable = responsable;
    }

    
    public int getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(int horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getDuracion() {
        return duracion;
    }

    public void setDuracion(LocalTime duracion) {
        this.duracion = duracion;
    }

    public String getResponsble() {
        return responsable;
    }

    public void setResponsble(String responsble) {
        this.responsable = responsble;
    }
    
      
    
}
