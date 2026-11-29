package com.example.tercerparcial;

public abstract class Vehiculo {
    private String marca;
    private String placa;
    private String modelo;
    public int numeroCajon;
    public Vehiculo(String marca,String placa, String modelo, int numeroCajon){
        this.marca=marca;
        this.modelo=modelo;
        this.placa=placa;
        this.numeroCajon=numeroCajon;
    }
    public String getMarca(){
        return marca;
    }
    public String getPlaca(){
        return placa;
    }
    public String getModelo(){
        return modelo;
    }
    public int getNumeroCajon() {
        return numeroCajon;
    }
    public abstract double calcularTarifa();
    @Override
    public String toString(){
        return "Marca: "+marca+" | Modelo: "+modelo+" | Placa: "+placa+
                " | Numero de cajon: "+numeroCajon+" | Tarifa: $" + calcularTarifa();
    }
}
