package org.example;

public class ProdutoLivro extends Produto {
    public ProdutoLivro(String nome, double precoBase) {
        setNome(nome);
        setPrecoBase(precoBase);
    }

    @Override
    public double calcularPreco() {
        return getPrecoBase() * 0.95;
    }
}