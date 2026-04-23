package org.example;

public class ProdutoRoupa extends Produto {
    private double descontoPercentual;

    public ProdutoRoupa(String nome, double preco, double estoque, double desconto) {
        setNome(nome);
        setPrecoUnitario(preco);
        setQuantidadeEmEstoque(estoque);
        this.descontoPercentual = desconto;
    }

    @Override
    public double calcularPreco(double quantidadeVendida) {
        baixarEstoque(quantidadeVendida);
        double precoComDesconto = getPrecoUnitario() * (1 - (descontoPercentual / 100));
        return precoComDesconto * quantidadeVendida;
    }
}
