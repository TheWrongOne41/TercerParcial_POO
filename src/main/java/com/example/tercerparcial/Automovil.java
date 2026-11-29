package com.example.tercerparcial;

public class Automovil extends Vehiculo{
    private float tarifa;
    public Automovil(String marca,String placa, String modelo, int numeroCajon){
        super(marca,placa,modelo,numeroCajon);
    }
    @Override
    public double calcularTarifa() {
        return 30.0;
    }
}
