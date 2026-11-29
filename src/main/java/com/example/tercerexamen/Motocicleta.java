package com.example.tercerexamen;

public class Motocicleta extends Vehiculo {

    //Mismos datos de la clase Vehiculo
    public Motocicleta(String placas, String marca, String modelo, int cajon) {
        super(placas, marca, modelo, cajon);
    }

    // Tarifa fija para las motocicletas
    @Override
    public double calcularTarifa() {
        return 15.00;
    }
}