package org.example;

public class VooDomestico extends Voo {
    public VooDomestico(String codigo, double distancia) {
        setCodigoVoo(codigo);
        setDistanciaKm(distancia);
    }

    @Override
    public double calcularPreco() {
        return getDistanciaKm() * 0.40;
    }
}