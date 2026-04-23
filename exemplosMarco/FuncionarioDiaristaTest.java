package if_oo_20261_heranca;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioDiaristaTest {

    @Test
    void deveCalcularSalario() {
        FuncionarioDiarista funcionario  = new FuncionarioDiarista();
        funcionario.setNumDias(20);
        funcionario.setSalarioDia(100.0f);
        assertEquals(2000.0f, funcionario.calcularSalario());
    }

}