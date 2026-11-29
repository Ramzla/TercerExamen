package com.example.tercerexamen;

import java.util.HashMap;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class Estacionamiento implements GestionArchivos {

    // Cantidad de cajones del estacionamiento
    private int totalCajones = 10;

    // Guarda los vehiculos por sus placas
    private HashMap<String, Vehiculo> vehiculos = new HashMap<>();

    // Guarda los errores del archivo
    private String errores = "";

    public void agregarVehiculo(Vehiculo vehiculo) throws DatoInvalidoException {

        // Miramos que el cajon sea valido
        if (vehiculo.getCajon() < 1 || vehiculo.getCajon() > totalCajones) {
            throw new DatoInvalidoException("Cajon fuera de rango");
        }

        // Miramos si las placas ya existen
        if (vehiculos.containsKey(vehiculo.getPlacas())) {
            throw new DatoInvalidoException("Placas repetidas");
        }

        // Miramos si el cajon esta ocupado
        for (Vehiculo vehiculoRegistrado : vehiculos.values()) {
            if (vehiculoRegistrado.getCajon() == vehiculo.getCajon()) {
                throw new DatoInvalidoException("Cajon ocupado");
            }
        }

        // Si no hay errores guardamos el vehiculo
        vehiculos.put(vehiculo.getPlacas(), vehiculo);
    }

    // Busqueda por placas
    public Vehiculo buscarVehiculo(String placas) {
        return vehiculos.get(placas);
    }

    // Vemos todos los vehiculos registrados
    public String mostrarVehiculos() {
        String texto = "";

        if (vehiculos.isEmpty()) {
            return "No hay vehiculos registrados";
        }

        for (Vehiculo vehiculoRegistrado : vehiculos.values()) {
            texto += "Placas: " + vehiculoRegistrado.getPlacas() + "\n";
            texto += "Marca: " + vehiculoRegistrado.getMarca() + "\n";
            texto += "Modelo: " + vehiculoRegistrado.getModelo() + "\n";
            texto += "Cajon: " + vehiculoRegistrado.getCajon() + "\n";
            texto += "Tarifa: " + String.format("$%.2f", vehiculoRegistrado.calcularTarifa()) + "\n\n";
        }

        return texto;
    }

    // Retiro de vehiculo por sus placas
    public Vehiculo retirarVehiculo(String placas) {
        return vehiculos.remove(placas);
    }

    // Cargamos los vehiculos
    @Override
    public void cargar(String ruta) throws IOException {
        errores = "";
        int numeroLinea = 0;

        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {

            String linea;

            // Lee el archivo linea por linea
            while ((linea = lector.readLine()) != null) {

                numeroLinea++;

                try {

                    String[] datos = linea.split(";", -1);

                    // Que tenga los 5 campos
                    if (datos.length != 5) {
                        throw new DatoInvalidoException("Numero incorrecto de campos");
                    }

                    // Mira que no existan los campos vacios
                    for (String dato : datos) {
                        if (dato.trim().isEmpty()) {
                            throw new DatoInvalidoException("Campos vacios");
                        }
                    }

                    String tipo = datos[0].trim();
                    String placas = datos[1].trim();
                    String marca = datos[2].trim();
                    String modelo = datos[3].trim();

                    int cajon;

                    // Miramos que el cajon sea un numero
                    try {
                        cajon = Integer.parseInt(datos[4].trim());
                    } catch (NumberFormatException e) {
                        throw new DatoInvalidoException("Cajon no numerico");
                    }

                    Vehiculo vehiculo;

                    // Creamos el vehiculo segun tipo
                    if (tipo.equalsIgnoreCase("Automovil")) {
                        vehiculo = new Automovil(placas, marca, modelo, cajon);

                    } else if (tipo.equalsIgnoreCase("Motocicleta")) {
                        vehiculo = new Motocicleta(placas, marca, modelo, cajon);

                    } else {
                        throw new DatoInvalidoException("Tipo desconocido");
                    }

                    // Agrega el vehiculo y miramos los datos
                    agregarVehiculo(vehiculo);

                } catch (DatoInvalidoException e) {

                    // Guarda linea y error
                    errores += "Linea " + numeroLinea + ": " + e.getMessage() + "\n";
                }
            }
        }
    }

    // Errores en ventana
    public String getErrores() {
        return errores;
    }

    // Guarda los vehiculos
    @Override
    public void guardar(String ruta) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta))) {

            for (Vehiculo vehiculoRegistrado : vehiculos.values()) {

                String tipo;

                // Mira el tipo de vehiculo
                if (vehiculoRegistrado instanceof Automovil) {
                    tipo = "Automovil";
                } else {
                    tipo = "Motocicleta";
                }

                // Guarda datos por punto y coma
                escritor.write(tipo + ";" +
                        vehiculoRegistrado.getPlacas() + ";" +
                        vehiculoRegistrado.getMarca() + ";" +
                        vehiculoRegistrado.getModelo() + ";" +
                        vehiculoRegistrado.getCajon());

                escritor.newLine();
            }
        }
    }


}

