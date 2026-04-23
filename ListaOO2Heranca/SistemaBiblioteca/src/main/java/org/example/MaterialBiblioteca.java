package org.example;

import java.time.LocalDate;

public abstract class MaterialBiblioteca {
    private String titulo;
    private int anoPublicacao;

    public abstract LocalDate calcularDataDevolucao(LocalDate dataEmprestimo);

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(int anoPublicacao) { this.anoPublicacao = anoPublicacao; }
}
