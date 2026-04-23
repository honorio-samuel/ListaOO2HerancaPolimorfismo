package if_oo_20261_heranca;

public abstract class Funcionario {
    private String nome;

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract float calcularSalario();
}
