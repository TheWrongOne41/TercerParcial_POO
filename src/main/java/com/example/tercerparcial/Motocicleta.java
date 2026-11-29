package com.example.tercerparcial;

public class Motocicleta extends Vehiculo{
    private float tarifa;
    public Motocicleta(String marca,String placa, String modelo, int numeroCajon){
        super(marca,placa,modelo,numeroCajon);
    }
    @Override
    public double calcularTarifa() {
        return 15.0;
    }
}
