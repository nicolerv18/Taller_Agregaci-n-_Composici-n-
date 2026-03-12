/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.editorial;

/**
 *
 * @author Niki
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Libro {

    private String titulo;
    private String ISBN;
    private LocalDate fechaPublicacion;
    private List<Capitulo> capitulos;
    private List<Autor> autores;

    public Libro(String titulo, String ISBN, LocalDate fechaPublicacion) {
        this.titulo = titulo;
        this.ISBN = ISBN;
        this.fechaPublicacion = fechaPublicacion;
        this.capitulos = new ArrayList<>();
        this.autores = new ArrayList<>();
    }

    public void agregarAutor(Autor autor) {
            this.autores.add(autor);
    }

    public void eliminarAutor(Autor autor) {
        this.autores.remove(autor);
    }


    public void agregarCapitulo(String titulo, int cantidadPaginas) {
        Capitulo capitulo= new Capitulo(titulo, cantidadPaginas);
        this.capitulos.add(capitulo);
    }
    
     public void eliminarCapitulo(Capitulo Capitulo) {
        this.capitulos.remove(Capitulo);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }
    

    
}
