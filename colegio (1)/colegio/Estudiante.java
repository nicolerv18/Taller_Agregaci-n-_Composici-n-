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
public class Estudiante {
    private String nombre;
    private int numeroIdentificacion;
    private int edad;
    private List<Curso> cursos;

    public Estudiante(String nombre, int numeroIdentificacion, int edad, List<Curso> cursos) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.edad = edad;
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

    public int getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(int numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    
    
}
