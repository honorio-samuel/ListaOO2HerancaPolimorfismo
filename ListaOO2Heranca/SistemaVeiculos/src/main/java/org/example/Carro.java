package org.example;

public class Carro extends Veiculo {
    public Carro(String marca, String modelo, double precoBase) {
        setMarca(marca);
        setModelo(modelo);
        setPrecoBase(precoBase);
    }

    @Override
    public double calcularCusto() {
        return getPrecoBase() * 1.5;
    }
}

