package com.example.tercerexamen;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.IOException;

public class InterfazEstacionamiento extends Application {

    private Estacionamiento estacionamiento = new Estacionamiento();

    @Override
    public void start(Stage stage) {

        // Escribir las placas
        Label etiquetaPlacas = new Label("Placas del vehiculo:");
        TextField campoPlacas = new TextField();
        campoPlacas.setPromptText("Escribe las placas");

        // Muestra los vehiculos y errores
        TextArea areaTexto = new TextArea();
        areaTexto.setEditable(false);
        areaTexto.setPromptText("Informacion del estacionamiento");

        // Botones
        Button botonCargar = new Button("Cargar archivo");
        Button botonMostrar = new Button("Mostrar vehículos");
        Button botonBuscar = new Button("Buscar");
        Button botonRetirar = new Button("Retirar");
        Button botonGuardar = new Button("Guardar archivo");

        // Carga los vehiculos del archivo
        botonCargar.setOnAction(e -> {

            FileChooser selector = new FileChooser();
            File archivo = selector.showOpenDialog(stage);

            if (archivo != null) {
                try {
                    Estacionamiento nuevoEstacionamiento = new Estacionamiento();
                    nuevoEstacionamiento.cargar(archivo.getPath());
                    estacionamiento = nuevoEstacionamiento;

                    areaTexto.setText(estacionamiento.mostrarVehiculos());

                    // Errores encontrados
                    if (!estacionamiento.getErrores().isEmpty()) {
                        areaTexto.appendText("\nErrores encontrados:\n");
                        areaTexto.appendText(estacionamiento.getErrores());
                    }

                } catch (IOException ex) {
                    areaTexto.setText("Error al cargar el archivo: " + ex.getMessage());
                }
            }
        });

        // Todos los vehiculos
        botonMostrar.setOnAction(e -> {
            areaTexto.setText(estacionamiento.mostrarVehiculos());
        });

        // Busca el vehiculo por sus placas
        botonBuscar.setOnAction(e -> {

            String placas = campoPlacas.getText().trim();
            Vehiculo vehiculo = estacionamiento.buscarVehiculo(placas);

            if (vehiculo != null) {
                areaTexto.setText(
                        "Placas: " + vehiculo.getPlacas() + "\n" +
                                "Marca: " + vehiculo.getMarca() + "\n" +
                                "Modelo: " + vehiculo.getModelo() + "\n" +
                                "Cajon: " + vehiculo.getCajon() + "\n" +
                                "Tarifa: " + String.format("$%.2f", vehiculo.calcularTarifa())
                );
            } else {
                areaTexto.setText("Vehiculo no encontrado");
            }
        });

        // Retira vehiculo y libera cajon
        botonRetirar.setOnAction(e -> {

            String placas = campoPlacas.getText().trim();
            Vehiculo vehiculo = estacionamiento.retirarVehiculo(placas);

            if (vehiculo != null) {
                areaTexto.setText(
                        "Vehiculo retirado: " + vehiculo.getPlacas() + "\n" +
                                "Tarifa: " + String.format("$%.2f", vehiculo.calcularTarifa()) + "\n" +
                                "Cajon liberado: " + vehiculo.getCajon()
                );
            } else {
                areaTexto.setText("Vehiculo no encontrado");
            }
        });

        // Guarda vehiculos validos
        botonGuardar.setOnAction(e -> {

            try {
                estacionamiento.guardar("vehiculos_guardados.txt");
                areaTexto.setText("Vehiculos guardados correctamente");

            } catch (IOException ex) {
                areaTexto.setText("Error al guardar el archivo: " + ex.getMessage());
            }
        });

        // Acomodo los botones
        HBox botones = new HBox(10);
        botones.getChildren().addAll(botonCargar, botonMostrar,
                botonBuscar, botonRetirar, botonGuardar);

        // Acomodo los elementos
        VBox contenido = new VBox(10);
        contenido.getChildren().addAll(etiquetaPlacas, campoPlacas,
                botones, areaTexto);

        //Ventana estacionamiento
        Scene escena = new Scene(contenido, 600, 450);

        stage.setTitle("Estacionamiento");
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}