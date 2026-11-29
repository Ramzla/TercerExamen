package com.example.tercerexamen;

public class DatoInvalidoException extends Exception {

    // dato no valido
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}