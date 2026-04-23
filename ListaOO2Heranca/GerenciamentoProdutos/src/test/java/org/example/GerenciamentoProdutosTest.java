package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GerenciamentoProdutosTest {

    @Test
    void deveCalcularEletronicoESubtrairEstoque() {
        // Nome, Preço, Estoque Inicial
        ProdutoEletronico tv = new ProdutoEletronico("TV", 1000.0, 10.0);

        // Vende 2 unidades
        double resultado = tv.calcularPreco(2.0);

        assertEquals(2000.0, resultado);
        assertEquals(8.0, tv.getQuantidadeEmEstoque());
    }

    @Test
    void deveLancarExcecaoSeEstoqueForInsuficiente() {
        ProdutoAlimento feijao = new ProdutoAlimento("Feijão", 8.0, 5.0);

        // Tentar vender 6kg quando só tem 5kg deve dar erro
        assertThrows(IllegalArgumentException.class, () -> feijao.calcularPreco(6.0));
    }
}