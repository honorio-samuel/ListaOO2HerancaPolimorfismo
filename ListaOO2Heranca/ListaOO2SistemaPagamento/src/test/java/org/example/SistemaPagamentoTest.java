package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SistemaPagamentoTest {

    @Test
    void funcionarioComumDeveReceberApenasSalarioFixo() {
        FuncionarioComum comum = new FuncionarioComum(3000.0);

        assertEquals(3000.0, comum.calcularPagamento());
    }

    @Test
    void gerenteDeveReceberSalarioMaisBonus() {
        Gerente gerente = new Gerente(5000.0, 1500.0);

        // Salário (5000) + Bônus (1500) = 6500
        assertEquals(6500.0, gerente.calcularPagamento());
    }

    @Test
    void diretorDeveReceberSalarioMaisParticipacao() {
        Diretor diretor = new Diretor(10000.0, 5000.0);

        // Salário (10000) + Participação (5000) = 15000
        assertEquals(15000.0, diretor.calcularPagamento());
    }

    @Test
    void deveLancarExcecaoParaSalarioNegativoNoFuncionario() {
        FuncionarioComum comum = new FuncionarioComum(0);

        assertThrows(IllegalArgumentException.class, () -> comum.setSalarioMensal(-1.0));
    }

    @Test
    void deveLancarExcecaoParaBonusNegativoNoGerente() {
        assertThrows(IllegalArgumentException.class, () -> new Gerente(3000.0, -500.0));
    }
}