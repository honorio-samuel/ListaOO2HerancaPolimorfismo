package if_oo_20261_heranca;

public class FuncionarioHorista extends Funcionario {

    private float salarioHora;
    private int numDias;
    private int numHorasDia;

    public float getSalarioHora() {
        return this.salarioHora;
    }

    public void setSalarioHora(float salarioHora) {
        this.salarioHora = salarioHora;
    }

    public int getNumDias() {
        return this.numDias;
    }

    public void setNumDias(int numDias) {
        this.numDias = numDias;
    }

    public int getNumHorasDia() {
        return this.numHorasDia;
    }

    public void setNumHorasDia(int numHorasDia) {
        this.numHorasDia = numHorasDia;
    }

    public float calcularSalario() {
        return this.salarioHora * this.numDias * this.numHorasDia;
    }
}

