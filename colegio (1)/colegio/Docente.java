/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.colegio;

import java.util.List;

/**
 *
 * @author Niki
 */
public class Docente {
    private String nombre;
    private String numeroIdentificacion;
    private String materia;
    private List<Curso> cursos;

    public Docente(String nombre, String numeroIdentificacion, String materia, List<Curso> cursos) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.materia = materia;
        this.cursos = cursos;
    }


    public void agregarCurso( Curso Curso){
        this.cursos.add(Curso);
    }
    
    public void eliminarCurso( Curso Curso){
        this.cursos.remove(Curso);
    }

    public String getNombre() {
        return nombre;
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

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }
    
    
    
    
}
