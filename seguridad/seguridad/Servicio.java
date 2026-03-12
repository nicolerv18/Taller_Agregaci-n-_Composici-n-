/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seguridad;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Niki
 */
public class Servicio {
    private String tipoServicio;
    private LocalDate fechaIncio;
    private int duracion;
    private List<turno> turnos;

    public Servicio(String tipoServicio, LocalDate fechaIncio, int duracion, List<turno> turnos) {
        this.tipoServicio = tipoServicio;
        this.fechaIncio = fechaIncio;
        this.duracion = duracion;
        this.turnos = turnos;
    }
    
    public void agregarTurno( String tipo, int horaInicio, int horaFin ){
      turno turno1 = new turno(tipo, horaInicio, horaFin);
      turnos.add(turno1);
    }
    
    
    public void eliminarTurno( turno  turno ){
        this.turnos.add(turno);
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public LocalDate getFechaIncio() {
        return fechaIncio;
    }

    public void setFechaIncio(LocalDate fechaIncio) {
        this.fechaIncio = fechaIncio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    
    
}
