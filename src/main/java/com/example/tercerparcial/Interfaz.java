package com.example.tercerparcial;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class Interfaz extends Application {

    public Estacionamiento estacionamiento;

    private TextField txtPlacas;
    private TextField txtMarca;
    private TextField txtModelo;
    private TextField txtCajon;
    private TextField placastexto;

    private ComboBox<String> comboTipo;

    private TextArea area;

    @Override
    public void start(Stage stage) {
        estacionamiento = new Estacionamiento();

        Label titulo = new Label(
                "Administración del estacionamiento");
        titulo.setFont(new Font(20));
        txtPlacas = new TextField();
        txtPlacas.setPromptText("Ingrese las placas");
        placastexto = new TextField();
        placastexto.setPromptText("Ingrese las placas");

        txtMarca = new TextField();
        txtMarca.setPromptText("Ingrese la marca");

        txtModelo = new TextField();
        txtModelo.setPromptText("Ingrese el modelo");

        txtCajon = new TextField();
        txtCajon.setPromptText("Número de cajón (1-10)");
        comboTipo = new ComboBox<>();
        comboTipo.getItems().addAll("Automovil", "Motocicleta");
        comboTipo.setPromptText("Seleccione el tipo");
        comboTipo.setMaxWidth(Double.MAX_VALUE);

        area = new TextArea();
        area.setEditable(false);
        area.setPrefRowCount(12);

        Button btnCargar = new Button("Cargar archivo");
        Button btnMostrar = new Button("Mostrar vehículos");
        Button btnBuscar = new Button("Buscar");
        Button btnRetirar = new Button("Retirar");
        Button btnGuardar = new Button("Guardar archivo");
        Button btnRegistrar = new Button("Registrar vehículo");

        // correlación: registra un automóvil o motocicleta.
        btnRegistrar.setOnAction(e -> {
            try {
                String placas = txtPlacas.getText().trim();
                String marca = txtMarca.getText().trim();
                String modelo = txtModelo.getText().trim();
                if (placas.isEmpty() || marca.isEmpty()
                        || modelo.isEmpty() || txtCajon.getText().trim().isEmpty()) {
                    area.setText("Error: todos los campos son obligatorios.");
                    return;
                }
                if (comboTipo.getValue() == null) {
                    area.setText("Error: seleccione un tipo de vehículo.");
                    return;
                }
                int cajon = Integer.parseInt(txtCajon.getText().trim());
                Vehiculo vehiculo;
                if (comboTipo.getValue().equals("Automovil")) {
                    vehiculo = new Automovil(marca,placas, modelo, cajon);
                } else {
                    vehiculo = new Motocicleta(marca,placas, modelo, cajon);
                }
                estacionamiento.agregarVehiculo(vehiculo);
                area.setText("Vehículo registrado correctamente.\n\n"
                        + vehiculo.toString());
                txtPlacas.clear();
                txtMarca.clear();
                txtModelo.clear();
                txtCajon.clear();
                comboTipo.setValue(null);
            } catch (NumberFormatException ex) {
                area.setText("Error: el cajón debe ser numérico.");
            } catch (DatoInvalidoException ex) {
                area.setText("Error: " + ex.getMessage());
            }
        });

        btnCargar.setOnAction(e -> {
            FileChooser selector = new FileChooser();
            selector.setTitle("Seleccionar archivo");
            File archivo = selector.showOpenDialog(stage);

            if (archivo != null) {
                estacionamiento.cargar(archivo.getAbsolutePath());
                area.setText("Lectura del archivo finalizada.\n");
            }
        });

        btnMostrar.setOnAction(e -> {
            area.setText(estacionamiento.mostrarVehiculos());
        });

        btnBuscar.setOnAction(e -> {
            String placa = placastexto.getText().trim();
            Vehiculo v = estacionamiento.buscarVehiculos(placa);

            if (v != null) {
                area.setText(v.toString());
            } else {
                area.setText("Vehículo no encontrado.");
            }
        });

        btnRetirar.setOnAction(e -> {
            String placas = placastexto.getText().trim();

            if (estacionamiento.quitarVehiculo(placas)) {
                area.setText("Vehículo retirado correctamente.");
            } else {
                area.setText("No se encontró el vehículo.");
            }
        });
        btnGuardar.setOnAction(e -> {
            FileChooser selector = new FileChooser();
            selector.setTitle("Guardar vehículos");
            selector.setInitialFileName("vehiculos_guardados.txt");
            File archivo = selector.showSaveDialog(stage);

            if (archivo != null) {
                estacionamiento.guardar(archivo.getAbsolutePath());
                area.setText("Archivo guardado.");
            }
        });

        VBox contenido = new VBox(
                10,
                titulo,
                new Label("Tipo de vehículo:"),
                comboTipo,
                new Label("Placas:"),
                txtPlacas,
                new Label("Marca:"),
                txtMarca,
                new Label("Modelo:"),
                txtModelo,
                new Label("Número de cajón:"),
                txtCajon,
                btnRegistrar,
                new Separator(),
                new Label("Placas (para buscar):"),
                placastexto,
                new HBox(10, btnCargar, btnMostrar),
                new HBox(10, btnBuscar, btnRetirar),
                btnGuardar,
                new Label("Información:"),
                area
        );
        contenido.setPadding(new Insets(20));

        Scene escena = new Scene(contenido, 600, 700);

        stage.setTitle("Administración del estacionamiento");
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
