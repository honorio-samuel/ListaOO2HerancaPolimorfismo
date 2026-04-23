package org.example;

public abstract class Funcionario {
    private double salarioMensal;

    public Funcionario() {
    }

    public abstract double calcularPagamento();

    public double getSalarioMensal() {
        return salarioMensal;
    }

    public void setSalarioMensal(double salarioMensal) {
        if (salarioMensal < 0) {
            throw new IllegalArgumentException("O salário não pode ser negativo");
        }
        this.salarioMensal = salarioMensal;
    }
}