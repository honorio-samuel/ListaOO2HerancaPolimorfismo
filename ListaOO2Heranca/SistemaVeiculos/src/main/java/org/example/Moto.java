package org.example;

public class Moto extends Veiculo {
    public Moto(String marca, String modelo, double precoBase) {
        setMarca(marca);
        setModelo(modelo);
        setPrecoBase(precoBase);
    }

    @Override
    public double calcularCusto() {
        return getPrecoBase() * 1.2;
    }
}