package org.example;

public class VooInternacional extends Voo {
    public VooInternacional(String codigo, double distancia) {
        setCodigoVoo(codigo);
        setDistanciaKm(distancia);
    }

    @Override
    public double calcularPreco() {
        return (getDistanciaKm() * 0.60) + 150.00;
    }
}