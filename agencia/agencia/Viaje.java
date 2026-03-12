/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agencia;

/**
 *
 * @author Niki
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Viaje {

    private String destino;
    private LocalDate fecha;
    private float costo;
    private List<Reserva> reservas;
    private List<Actividad> actividades;
    private List<Cliente> clientes;

    public Viaje(String destino, LocalDate fecha, float costo) {
        this.destino = destino;
        this.fecha = fecha;
        this.costo = costo;
        this.reservas = new ArrayList<>();
        this.actividades = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    public void agregarReserva(String responsable, LocalDate fechaInicio, LocalDate fechaFin) {
        Reserva reserva= new Reserva(responsable, fechaInicio, fechaFin);
        this.reservas.add(reserva);
    }

    public void eliminarReserva( Reserva Reserva){
        this.reservas.add(Reserva);
    }

    public void agregarActividad(String nombre, LocalDate fecha, String categoria) {
        Actividad actividad = new Actividad(nombre, fecha, categoria);
        this.actividades.add(actividad);
    }

    public void eliminarActividad(Actividad actividad) {    
        this.actividades.remove(actividad);
    }

    public void agregarCliente(Cliente cliente) {
            this.clientes.add(cliente);
    }

    public void eliminarCliente(Cliente cliente) {
        this.clientes.remove(cliente);
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public float getCosto() {
        return costo;
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }

   
}
