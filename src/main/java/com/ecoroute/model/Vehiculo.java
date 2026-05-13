package com.ecoroute.model;
import java.util.ArrayList;
import java.util.List;

public class Vehiculo {
    private String patente;
    private double capacidad;
    private String modelo;
    private List<Contenedor> contenedoresAsignados = new ArrayList<>();

    public Vehiculo(String patente, double capacidad, String modelo) {
        this.patente = patente;
        this.capacidad = capacidad;
        this.modelo = modelo;
    }

    public void iniciarRuta() {
        System.out.println("Ruta iniciada");
    }

    public void registrarRecogida(Contenedor c) {
        throw new UnsupportedOperationException("No implementado");
    }
}
