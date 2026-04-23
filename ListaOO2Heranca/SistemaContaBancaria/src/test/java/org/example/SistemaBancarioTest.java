package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SistemaBancarioTest {

    @Test
    void contaCorrenteDeveCobrarTaxaNoDeposito() {
        ContaCorrente cc = new ContaCorrente("123", "Samuel", 100.0);
        cc.depositar(50.0);
        // 100 + (50 - 1.50) = 148.50
        assertEquals(148.50, cc.getSaldo());
    }

    @Test
    void contaPoupancaDeveRenderJuros() {
        ContaPoupanca cp = new ContaPoupanca("456", "Maria", 1000.0);
        cp.calcularJuros();
        // 1000 + 0.5% = 1005.0
        assertEquals(1005.0, cp.getSaldo());
    }

    @Test
    void naoDevePermitirSaqueAcimaDoSaldo() {
        ContaCorrente cc = new ContaCorrente("123", "Teste", 50.0);
        assertThrows(IllegalArgumentException.class, () -> cc.sacar(60.0));
    }
}