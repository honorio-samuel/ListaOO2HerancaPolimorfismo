package org.example;

public abstract class Voo {
    private String codigoVoo;
    private double distanciaKm;

    public abstract double calcularPreco();

    public String getCodigoVoo() { return codigoVoo; }
    public void setCodigoVoo(String codigoVoo) { this.codigoVoo = codigoVoo; }

    public double getDistanciaKm() { return distanciaKm; }
    public void setDistanciaKm(double distanciaKm) {
        if (distanciaKm <= 0) throw new IllegalArgumentException("Distância inválida");
        this.distanciaKm = distanciaKm;
    }
}