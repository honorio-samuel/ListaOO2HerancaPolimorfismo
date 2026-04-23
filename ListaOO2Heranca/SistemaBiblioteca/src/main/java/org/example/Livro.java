package org.example;

import java.time.LocalDate;

public class Livro extends MaterialBiblioteca {
    public Livro(String titulo, int ano) {
        setTitulo(titulo);
        setAnoPublicacao(ano);
    }

    @Override
    public LocalDate calcularDataDevolucao(LocalDate dataEmprestimo) {
        return dataEmprestimo.plusDays(15);
    }
}