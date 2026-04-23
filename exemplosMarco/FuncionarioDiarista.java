package if_oo_20261_heranca;

public class FuncionarioDiarista extends Funcionario {

    private float salarioDia;
    private int numDias;

    public float getSalarioDia() {
        return this.salarioDia;
    }

    public void setSalarioDia(float salarioDia) {
        this.salarioDia = salarioDia;
    }

    public int getNumDias() {
        return this.numDias;
    }

    public void setNumDias(int numDias) {
        this.numDias = numDias;
    }

    public float calcularSalario() {
        return this.numDias * this.salarioDia;
    }
}
