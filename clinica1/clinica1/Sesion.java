/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica1;

import java.time.LocalDate;

/**
 *
 * @author Niki
 */
public class Sesion {
    private LocalDate fecha;
    private String procedimiento;

    public Sesion(LocalDate fecha, String procedimiento) {
        this.fecha = fecha;
        this.procedimiento = procedimiento;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getProcedimiento() {
        return procedimiento;
    }

    public void setProcedimiento(String procedimiento) {
        this.procedimiento = procedimiento;
    }
    
    
 
}
