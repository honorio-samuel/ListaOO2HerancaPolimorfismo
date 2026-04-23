package if_oo_20261_heranca;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioHoristaTest {

    @Test
    void deveCalcularSalario() {
        FuncionarioHorista funcionario = new FuncionarioHorista();
        funcionario.setNumDias(30);
        funcionario.setNumHorasDia(10);
        funcionario.setSalarioHora(10.0f);
        assertEquals(3000.0f, funcionario.calcularSalario());
    }

}