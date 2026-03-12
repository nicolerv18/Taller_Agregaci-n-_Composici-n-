/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.editorial;

/**
 *
 * @author Niki
 */
import java.util.ArrayList;
import java.util.List;

public class Autor {

    private String nombre;
    private int edad;
    private int cantidadLibros;
    private List<Libro> libros;

    public Autor(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.cantidadLibros = 0;
        this.libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
            this.libros.add(libro);
    }

    public void eliminarLibro(Libro libro) {
        this.libros.remove(libro);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getCantidadLibros() {
        return cantidadLibros;
    }

    public void setCantidadLibros(int cantidadLibros) {
        this.cantidadLibros = cantidadLibros;
    }

    
}
