package org.example;

import java.time.LocalDate;

public class Filme extends MaterialBiblioteca {
    public Filme(String titulo, int ano) {
        setTitulo(titulo);
        setAnoPublicacao(ano);
    }

    @Override
    public LocalDate calcularDataDevolucao(LocalDate dataEmprestimo) {
        return dataEmprestimo.plusDays(5);
    }
}
