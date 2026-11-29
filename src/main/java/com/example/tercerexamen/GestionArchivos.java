package com.example.tercerexamen;

import java.io.IOException;

public interface GestionArchivos {

    // Guarda los vehiculos - archivo de texto
    void guardar(String ruta) throws IOException;

    // Carga los vehiculos - archivo de texto
    void cargar(String ruta) throws IOException;
}