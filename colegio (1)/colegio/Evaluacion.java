/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.colegio;

import java.time.LocalDate;

/**
 *
 * @author Niki
 */
public class Evaluacion {
    private String tipoEvaluacion;
    private int porcentaje;
    private LocalDate fecha;

    public Evaluacion(String tipoEvaluacion, int porcentaje, LocalDate fecha) {
        this.tipoEvaluacion = tipoEvaluacion;
        this.porcentaje = porcentaje;
        this.fecha = fecha;
    }

    public String getTipoEvaluacion() {
        return tipoEvaluacion;
    }

    public void setTipoEvaluacion(String tipoEvaluacion) {
        this.tipoEvaluacion = tipoEvaluacion;
    }

    public int getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(int porcentaje) {
        this.porcentaje = porcentaje;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    
    
    
}
