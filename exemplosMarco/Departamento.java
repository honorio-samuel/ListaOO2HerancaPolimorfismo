package if_oo_20261_heranca;

public class Departamento {

    private Funcionario chefe;

    public Funcionario getChefe() {
        return this.chefe;
    }

    public void setChefe(Funcionario chefe) {
        this.chefe = chefe;
    }

    public float calcularSalarioChefe() {
        return this.chefe.calcularSalario();
    }
}
