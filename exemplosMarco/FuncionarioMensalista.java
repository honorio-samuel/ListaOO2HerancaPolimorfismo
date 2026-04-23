package if_oo_20261_heranca;

public class FuncionarioMensalista extends Funcionario {

    private float salario;

    public float getSalario() {
        return this.salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    public float calcularSalario() {
        return this.salario;
    }
}
