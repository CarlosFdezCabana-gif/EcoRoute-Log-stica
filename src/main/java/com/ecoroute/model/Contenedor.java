package com.ecoroute.model;

public class Contenedor {
    private String ubicacion;
    private int nivelLlenado;

    public Contenedor(String ubicacion, int nivelLlenado) {
        this.ubicacion = ubicacion;
        this.nivelLlenado = nivelLlenado;
    }

    public void actualizarNivel(int nuevoNivel) {
        this.nivelLlenado = nuevoNivel;
    }

    public void marcarComoDañado() {
        throw new UnsupportedOperationException("No implementado");
    }
}
