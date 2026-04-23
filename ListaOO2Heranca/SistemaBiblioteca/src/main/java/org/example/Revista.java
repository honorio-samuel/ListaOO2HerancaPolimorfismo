package org.example;

import java.time.LocalDate;

public class Revista extends MaterialBiblioteca {
    public Revista(String titulo, int ano) {
        setTitulo(titulo);
        setAnoPublicacao(ano);
    }

    @Override
    public LocalDate calcularDataDevolucao(LocalDate dataEmprestimo) {
        return dataEmprestimo.plusDays(7);
    }
}
