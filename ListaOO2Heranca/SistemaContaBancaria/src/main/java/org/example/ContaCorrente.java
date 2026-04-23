package org.example;

public class ContaCorrente extends ContaBancaria {
    private final double TAXA_DEPOSITO = 1.50;

    public ContaCorrente(String numero, String titular, double saldoInicial) {
        setNumeroConta(numero);
        setTitular(titular);
        setSaldo(saldoInicial);
    }

    @Override
    public void depositar(double valor) {
        if (valor <= TAXA_DEPOSITO) {
            throw new IllegalArgumentException("Valor de depósito insuficiente para cobrir a taxa.");
        }
        setSaldo(getSaldo() + (valor - TAXA_DEPOSITO));
    }

    @Override
    public void sacar(double valor) {
        if (valor > getSaldo()) {
            throw new IllegalArgumentException("Saldo insuficiente para saque.");
        }
        setSaldo(getSaldo() - valor);
    }

    @Override
    public void calcularJuros() {
        // Conta corrente geralmente não rende juros, ou rende 0%
        System.out.println("Conta Corrente não possui rendimento de juros.");
    }
}