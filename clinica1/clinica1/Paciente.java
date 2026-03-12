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
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paciente {

    private String nombre;
    private String documento;
    private String telefono;
    private List<Tratamiento> tratamientos;

    public Paciente(String nombre, String documento, String telefono) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.tratamientos = new ArrayList<>();
    }

    public void agregarTratamiento(LocalDate fechaInicio, String diagnostico, Double costoEstimado) {
        Tratamiento tratamiento = new Tratamiento(fechaInicio, diagnostico, costoEstimado);
        tratamientos.add(tratamiento);
    }


    public List<Tratamiento> getTratamientos() {
        return tratamientos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    
}
