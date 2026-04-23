package org.example;

public class Gerente extends Funcionario {
    private double bonus;

    public Gerente(double salarioMensal, double bonus) {
        setSalarioMensal(salarioMensal);
        if (bonus < 0) {
            throw new IllegalArgumentException("O bónus não pode ser negativo");
        }
        this.bonus = bonus;
    }

    @Override
    public double calcularPagamento() {
        return getSalarioMensal() + bonus;
    }
}
