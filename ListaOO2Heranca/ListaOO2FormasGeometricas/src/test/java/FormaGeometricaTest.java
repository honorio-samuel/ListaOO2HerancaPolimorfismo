import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FormaGeometricaTest {

    @Test
    void deveCalcularAreaEPerimetroDoCirculo() {
        Circulo circulo = new Circulo(2.0);

        // Área: PI * 2² = 12.566...
        assertEquals(12.566, circulo.calcularArea(), 0.001);
        // Perímetro: 2 * PI * 2 = 12.566...
        assertEquals(12.566, circulo.calcularPerimetro(), 0.001);
    }

    @Test
    void deveCalcularAreaEPerimetroDoRetangulo() {
        Retangulo retangulo = new Retangulo(5.0, 2.0);

        assertEquals(10.0, retangulo.calcularArea());
        assertEquals(14.0, retangulo.calcularPerimetro());
    }

    @Test
    void deveLancarExcecaoParaRaioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new Circulo(-1.0));
    }
}