package org.example;

public class ProdutoAlimento extends Produto {
    public ProdutoAlimento(String nome, double precoPorQuilo, double estoqueQuilos) {
        setNome(nome);
        setPrecoUnitario(precoPorQuilo);
        setQuantidadeEmEstoque(estoqueQuilos);
    }

    @Override
    public double calcularPreco(double quilosVendidos) {
        baixarEstoque(quilosVendidos);
        return getPrecoUnitario() * quilosVendidos;
    }
}
