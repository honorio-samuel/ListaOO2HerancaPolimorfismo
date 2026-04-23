package if_oo_20261_heranca;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DepartamentoTest {

    @Test
    void deveCalcularSalarioFuncionarioMensalista() {
        Departamento departamento = new Departamento();
        FuncionarioMensalista funcionario = new FuncionarioMensalista();
        funcionario.setSalario(1000.0f);
        departamento.setChefe(funcionario);
        assertEquals(1000.0f, departamento.calcularSalarioChefe());
    }

    @Test
    void deveCalcularSalarioFuncionarioDiarista() {
        Departamento departamento = new Departamento();
        FuncionarioDiarista funcionario = new FuncionarioDiarista();
        funcionario.setSalarioDia(100.0f);
        funcionario.setNumDias(20);
        departamento.setChefe(funcionario);
        assertEquals(2000.0f, departamento.calcularSalarioChefe());
    }

    @Test
    void deveCalcularSalarioFuncionarioHorista() {
        Departamento departamento = new Departamento();
        FuncionarioHorista funcionario = new FuncionarioHorista();
        funcionario.setSalarioHora(10.0f);
        funcionario.setNumDias(30);
        funcionario.setNumHorasDia(10);
        departamento.setChefe(funcionario);
        assertEquals(3000.0f, departamento.calcularSalarioChefe());
    }

}