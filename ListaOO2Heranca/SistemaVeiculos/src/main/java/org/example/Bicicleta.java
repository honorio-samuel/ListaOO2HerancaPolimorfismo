package org.example;

public class Bicicleta extends Veiculo {
    public Bicicleta(String marca, String modelo, double precoBase) {
        setMarca(marca);
        setModelo(modelo);
        setPrecoBase(precoBase);
    }

    @Override
    public double calcularCusto() {
        return getPrecoBase() * 1.05;
    }
}
