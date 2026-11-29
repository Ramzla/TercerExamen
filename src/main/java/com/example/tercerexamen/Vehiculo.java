package com.example.tercerexamen;

public abstract class Vehiculo {

    // Datos que llevaran todos los vehiculos
    private String placas;
    private String marca;
    private String modelo;
    private int cajon;

    // Constructor para poner los datos del vehiculo
    public Vehiculo(String placas, String marca, String modelo, int cajon) {
        this.placas = placas;
        this.marca = marca;
        this.modelo = modelo;
        this.cajon = cajon;
    }

    //Las placas para buscar el vehiculo
    public String getPlacas() {
        return placas;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    // El cajon donde esta estacionado
    public int getCajon() {
        return cajon;
    }

    // La tarifa depende del tipo de vehiculo
    public abstract double calcularTarifa();
}