/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller_automotriz;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Niki
 */
public class Vehiculo {
    private String placa;
    private String modelo;
    private List<servicio> Servicios;

    public Vehiculo(String placa, String modelo) {
        this.placa = placa;
        this.modelo = modelo;
    }
    
     public void agregarServicio(String tipo, LocalDate fecha) {
         servicio servicio1 = new servicio(tipo, fecha);
         Servicios.add(servicio1);
    }
    public void eliminarServicio( servicio servicio){
        this.Servicios.remove(servicio);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    
    
    
}
