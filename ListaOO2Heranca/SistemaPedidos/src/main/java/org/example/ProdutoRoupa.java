package org.example;

public class ProdutoRoupa extends Produto {
    public ProdutoRoupa(String nome, double precoBase) {
        setNome(nome);
        setPrecoBase(precoBase);
    }

    @Override
    public double calcularPreco() {
        return getPrecoBase() * 0.80;
    }
}