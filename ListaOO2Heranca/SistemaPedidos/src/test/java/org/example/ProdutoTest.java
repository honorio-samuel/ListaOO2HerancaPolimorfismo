package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoTestTest {

    @Test
    void produtoEletronicoDeveTerDezPorCentoDeDesconto() {
        ProdutoEletronico celular = new ProdutoEletronico("Smartphone", 1000.0);
        // 1000 - 10% = 900
        assertEquals(900.0, celular.calcularPreco());
    }

    @Test
    void produtoRoupaDeveTerVintePorCentoDeDesconto() {
        ProdutoRoupa camisa = new ProdutoRoupa("Camisa", 100.0);
        // 100 - 20% = 80
        assertEquals(80.0, camisa.calcularPreco());
    }

    @Test
    void produtoLivroDeveTerCincoPorCentoDeDesconto() {
        ProdutoLivro livro = new ProdutoLivro("Livro Java", 100.0);
        // 100 - 5% = 95
        assertEquals(95.0, livro.calcularPreco());
    }

    @Test
    void naoDevePermitirPrecoNegativo() {
        ProdutoEletronico p = new ProdutoEletronico("Teste", 0);
        assertThrows(IllegalArgumentException.class, () -> p.setPrecoBase(-10.0));
    }
}