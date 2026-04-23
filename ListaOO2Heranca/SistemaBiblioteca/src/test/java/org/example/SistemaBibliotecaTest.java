package org.example;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class SistemaBibliotecaTest {

    @Test
    void livroDeveDevolverEmQuinzeDias() {
        Livro livro = new Livro("Java para Iniciantes", 2023);
        LocalDate hoje = LocalDate.of(2024, 1, 1);
        LocalDate esperado = LocalDate.of(2024, 1, 16);

        assertEquals(esperado, livro.calcularDataDevolucao(hoje));
    }

    @Test
    void revistaDeveDevolverEmSeteDias() {
        Revista revista = new Revista("Super Interessante", 2024);
        LocalDate hoje = LocalDate.of(2024, 1, 1);
        LocalDate esperado = LocalDate.of(2024, 1, 8);

        assertEquals(esperado, revista.calcularDataDevolucao(hoje));
    }

    @Test
    void filmeDeveDevolverEmCincoDias() {
        Filme filme = new Filme("Oppenheimer", 2023);
        LocalDate hoje = LocalDate.of(2024, 1, 1);
        LocalDate esperado = LocalDate.of(2024, 1, 6);

        assertEquals(esperado, filme.calcularDataDevolucao(hoje));
    }
}