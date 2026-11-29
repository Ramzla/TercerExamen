package com.example.tercerexamen;

public class Automovil extends Vehiculo {

    // Constructor de Vehiculo para poner los datos
    public Automovil(String placas, String marca, String modelo, int cajon) {
        super(placas, marca, modelo, cajon);
    }

    // Tarifa fija para los automoviles
    @Override
    public double calcularTarifa() {
        return 30.00;
    }
}