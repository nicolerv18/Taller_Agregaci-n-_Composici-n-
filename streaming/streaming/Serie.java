/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streaming;

import java.util.List;

/**
 *
 * @author Niki
 */
public class Serie {
    private String nombre;
    private String genero;
    private String categoria;
    private List<Temporada> temporadas;

    public Serie(String nombre, String genero, String categoria) {
        this.nombre = nombre;
        this.genero = genero;
        this.categoria = categoria;
    }
    
    public void agregarTemporada( int numero, int cantidadEpisodios){
        Temporada temporada = new Temporada( numero, cantidadEpisodios);
        temporadas.add(temporada);
    }
    
    
    
}
