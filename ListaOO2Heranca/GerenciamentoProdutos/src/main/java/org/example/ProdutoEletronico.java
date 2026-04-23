package org.example;

public class ProdutoEletronico extends Produto {
    public ProdutoEletronico(String nome, double preco, double estoque) {
        setNome(nome);
        setPrecoUnitario(preco);
        setQuantidadeEmEstoque(estoque);
    }

    @Override
    public double calcularPreco(double quantidadeVendida) {
        baixarEstoque(quantidadeVendida);
        return getPrecoUnitario() * quantidadeVendida;
    }
}
