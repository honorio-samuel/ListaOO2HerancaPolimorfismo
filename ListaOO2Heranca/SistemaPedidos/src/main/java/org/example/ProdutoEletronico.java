package org.example;

public class ProdutoEletronico extends Produto {
    public ProdutoEletronico(String nome, double precoBase) {
        setNome(nome);
        setPrecoBase(precoBase);
    }

    @Override
    public double calcularPreco() {
        return getPrecoBase() * 0.90;
    }
}