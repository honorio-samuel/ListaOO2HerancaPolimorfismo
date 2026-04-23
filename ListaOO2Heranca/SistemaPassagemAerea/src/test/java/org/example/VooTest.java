package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VooTest {

    @Test
    void deveCalcularPrecoVooDomestico() {
        // 500km * 0.40 = 200.0
        VooDomestico voo = new VooDomestico("G31234", 500.0);
        assertEquals(200.0, voo.calcularPreco());
    }

    @Test
    void deveCalcularPrecoVooInternacional() {
        // (1000km * 0.60) + 150.00 = 750.0
        VooInternacional voo = new VooInternacional("AF456", 1000.0);
        assertEquals(750.0, voo.calcularPreco());
    }

    @Test
    void deveValidarDistanciaInvalida() {
        VooDomestico voo = new VooDomestico("Erro", 10);
        assertThrows(IllegalArgumentException.class, () -> voo.setDistanciaKm(-5.0));
    }
}