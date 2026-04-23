package if_oo_20261_heranca;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioMensalistaTest {

    @Test
    void deveCalcularSalario() {
        FuncionarioMensalista funcionario =  new FuncionarioMensalista();
        funcionario.setSalario(1000.0f);
        assertEquals(1000.0f, funcionario.calcularSalario());
    }
}