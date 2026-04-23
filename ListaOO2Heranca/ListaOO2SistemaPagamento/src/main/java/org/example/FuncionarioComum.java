package org.example;

public class FuncionarioComum extends Funcionario {

    public FuncionarioComum(double salarioMensal) {
        setSalarioMensal(salarioMensal);
    }

    @Override
    public double calcularPagamento() {
        return getSalarioMensal();
    }
}