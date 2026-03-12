/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.colegio;

import java.util.List;
import java.time.LocalDate;
 /*
 * @author Niki
 */
public class Curso {
    private String nombre;
    private int codigo;
    private List<Evaluacion> evaluaciones;

    public Curso(String nombre, int codigo, List<Evaluacion> evaluaciones) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.evaluaciones = evaluaciones;
    }
    
    public void agregarEvaluacion( String tipoEvaluacion, int porcentaje, LocalDate fecha){
        Evaluacion evaluacion = new Evaluacion(tipoEvaluacion, porcentaje,fecha);
        evaluaciones.add(evaluacion);
    }
    public void elimiianrEvaluacion( Evaluacion Evaluacion){
       this.evaluaciones.add(Evaluacion);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    
}
