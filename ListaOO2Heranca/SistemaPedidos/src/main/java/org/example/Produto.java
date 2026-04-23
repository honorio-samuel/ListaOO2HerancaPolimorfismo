package org.example;

public abstract class Produto {
    private String nome;
    private double precoBase;

    public Produto() {

    }

    public abstract double calcularPreco();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        if (precoBase < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo");
        }
        this.precoBase = precoBase;
    }
}
