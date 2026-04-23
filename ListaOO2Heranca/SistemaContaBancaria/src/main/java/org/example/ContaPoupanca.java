package org.example;

public class ContaPoupanca extends ContaBancaria {
    private final double TAXA_JUROS = 0.005; // 0.5% ao mês

    public ContaPoupanca(String numero, String titular, double saldoInicial) {
        setNumeroConta(numero);
        setTitular(titular);
        setSaldo(saldoInicial);
    }

    @Override
    public void depositar(double valor) {
        setSaldo(getSaldo() + valor);
    }

    @Override
    public void sacar(double valor) {
        if (valor > getSaldo()) {
            throw new IllegalArgumentException("Saldo insuficiente na poupança.");
        }
        setSaldo(getSaldo() - valor);
    }

    @Override
    public void calcularJuros() {
        double rendimento = getSaldo() * TAXA_JUROS;
        setSaldo(getSaldo() + rendimento);
    }
}
