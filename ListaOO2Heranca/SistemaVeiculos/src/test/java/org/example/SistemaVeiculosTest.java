package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SistemaVeiculosTest {

    @Test
    void carroDeveCalcularCustoComFatorUmPontoCinco() {
        Carro carro = new Carro("Toyota", "Corolla", 100000.0);
        assertEquals(150000.0, carro.calcularCusto());
    }

    @Test
    void motoDeveCalcularCustoComFatorUmPontoDois() {
        Moto moto = new Moto("Honda", "CB500", 30000.0);
        assertEquals(36000.0, moto.calcularCusto());
    }

    @Test
    void bicicletaDeveCalcularCustoComFatorUmPontoZeroCinco() {
        Bicicleta bike = new Bicicleta("Specialized", "Rockhopper", 5000.0);
        assertEquals(5250.0, bike.calcularCusto());
    }
}