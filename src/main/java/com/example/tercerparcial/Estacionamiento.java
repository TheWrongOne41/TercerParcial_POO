package com.example.tercerparcial;

import java.io.*;
import java.util.HashMap;

public class Estacionamiento implements GestionArchivos{
    private HashMap <String,Vehiculo> vehiculos;
    private StringBuilder mensajes = new StringBuilder();

    public Estacionamiento(){
        vehiculos=new HashMap<>();
    }
    public boolean existePlaca(String placa){
        return vehiculos.containsKey(placa);
    }
    public boolean cajonOcupado(int numeroCajon){
        for (Vehiculo v : vehiculos.values()) {
            if (v.getNumeroCajon() == numeroCajon) {
                return true;
            }
        }
        return false;
    }
    public void agregarVehiculo(Vehiculo vehiculo) throws DatoInvalidoException{
        String placa=vehiculo.getPlaca();
        if(vehiculo ==null){
            throw new DatoInvalidoException("Vehiculo invalido.");
        }
        if(vehiculo.getPlaca().isEmpty()){
            throw new DatoInvalidoException("Vehiculo sin placas.");
        }
        if(existePlaca(vehiculo.getPlaca())){
            throw new DatoInvalidoException("Placas duplicadas.");
        }
        int cajon = vehiculo.getNumeroCajon();

        if (cajon < 1 || cajon > 10) {
            throw new DatoInvalidoException("El cajón debe estar entre 1 y 10.");
        }
        if (cajonOcupado(cajon)) {
            throw new DatoInvalidoException("El cajón " + cajon + " ya está ocupado.");
        }
        vehiculos.put(placa,vehiculo);
        System.out.println("Vehículo agregado: " + placa);
        System.out.println("Placas guardadas: " + vehiculos.keySet());
    }
    public Vehiculo buscarVehiculos(String placas){
        return vehiculos.get(placas);
    }
    public boolean quitarVehiculo(String placas){
        return vehiculos.remove(placas)!=null;
    }
    public String mostrarVehiculos(){
        if (vehiculos.isEmpty()) {
            return "No hay vehículos registrados.";
        }
        StringBuilder resultado = new StringBuilder();
        for (Vehiculo v : vehiculos.values()) {
            resultado.append(v).append("\n");
        }
        return resultado.toString();
    }

    @Override
    public void cargar(String ruta) {
        try(BufferedReader lector = new BufferedReader(new FileReader(ruta))){
            String linea;
            int numeroLinea=0;
            while((linea=lector.readLine())!=null){
                numeroLinea++;
                try{
                    String[] datos=linea.split(";",-1);
                    if(datos.length != 5){
                        throw new DatoInvalidoException(
                                "Número incorrecto de campos.");
                    }
                    for (String dato : datos){
                        if(dato.trim().isEmpty()){
                            throw new DatoInvalidoException("Existen campos vacíos.");
                        }
                    }
                    String tipo = datos[0].trim();
                    String placas = datos[2].trim();
                    String marca = datos[1].trim();
                    String modelo = datos[3].trim();
                    int cajon;
                    try {
                        cajon = Integer.parseInt(datos[4].trim());
                    } catch (NumberFormatException e) {
                        throw new DatoInvalidoException("El número de cajón no es numérico.");
                    }
                    Vehiculo vehiculo;
                    if (tipo.equalsIgnoreCase("Automovil")) {
                        vehiculo = new Automovil(placas, marca, modelo, cajon);
                    } else if (tipo.equalsIgnoreCase("Motocicleta")) {
                        vehiculo = new Motocicleta(placas, marca, modelo, cajon);
                    } else {
                        throw new DatoInvalidoException("Tipo de vehículo desconocido.");
                    }
                    agregarVehiculo(vehiculo);
                }catch (DatoInvalidoException e){
                    mensajes.append("Error en línea " + numeroLinea + ": "+ e.getMessage() + "\n");
                }
            }
        }catch (IOException e){
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }
    @Override
    public void guardar(String ruta) {
        try(BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta))){
            for(Vehiculo v:vehiculos.values()){
                String tipo;
                if (v instanceof Automovil) {
                    tipo = "Automovil";
                } else {
                    tipo = "Motocicleta";
                }
                escritor.write(tipo + ";" + v.getPlaca() + ";" + v.getMarca() + ";" +
                        v.getModelo() + ";" + v.getNumeroCajon());
                escritor.newLine();
            }
        }catch (IOException exception){
            System.out.println("Error al guardar archivo: " + exception.getMessage());
        }
    }
    public String getMensajes() {
        return mensajes.toString();
    }
}
