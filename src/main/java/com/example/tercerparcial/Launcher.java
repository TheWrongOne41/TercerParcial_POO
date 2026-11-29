package com.example.tercerparcial;


public class Launcher {
    public static void main(String[] args) {
        // correlación: crea una instancia independiente del estacionamiento.
        Estacionamiento nuevoEstacionamiento =
                new Estacionamiento();

        // correlación: recupera los vehículos guardados anteriormente.
        nuevoEstacionamiento.cargar(
                "vehiculos_guardados.txt");

        System.out.println(
                nuevoEstacionamiento.mostrarVehiculos());
    }
}
