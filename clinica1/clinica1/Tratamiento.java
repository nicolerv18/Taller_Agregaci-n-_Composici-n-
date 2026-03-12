/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica1;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Niki
 */
public class Tratamiento {
    private LocalDate fechaInicio;
    private String diagnostico;
    private Double costoEstimado;
    private ArrayList<Sesion> Sesiones;
    private Paciente paciente;
    private Odontolgo odontologo;

    public Tratamiento(LocalDate fechaInicio, String diagnostico, Double costoEstimado) {
        this.fechaInicio = fechaInicio;
        this.diagnostico = diagnostico;
        this.costoEstimado = costoEstimado;
        this.Sesiones = new ArrayList<>();
    }
    
    
    
        public void agregarSesiones(LocalDate fecha, String procedimiento) {
        Sesion sesion1 = new Sesion( fecha, procedimiento);
        Sesiones.add(sesion1);
    }

    
    public void eliminarSesion( Sesion Sesion){
        this.Sesiones.remove(Sesion);
        
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public Double getCostoEstimado() {
        return costoEstimado;
    }

    public void setCostoEstimado(Double costoEstimado) {
        this.costoEstimado = costoEstimado;
    }

 
    
    
}
