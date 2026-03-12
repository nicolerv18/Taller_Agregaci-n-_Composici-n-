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
public class Temporada {
    private int numero;
    private int cantidadEpisodios;
    private List<Episodio> Episodios; 

    public Temporada(int numero, int cantidadEpisodios) {
        this.numero = numero;
        this.cantidadEpisodios = cantidadEpisodios;
    }


    public void agregarEpisodio(String titulo, int duracion){
        Episodio episodio = new Episodio(titulo, duracion);
        Episodios.add(episodio);
    }
    
    public void eliminarEpisodio( Episodio Episodio){
        this.Episodios.remove(Episodio);
    }
}
