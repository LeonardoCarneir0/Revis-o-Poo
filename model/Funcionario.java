package model;

public class Funcionario extends Pessoa {
    protected double salarioBase;

    public Funcionario(String nome, String cpf, String email, double salario) {
        super(nome, cpf, email);
        this.salarioBase = salario;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public double calcularSalario() {
        return salarioBase;
    }

    @Override
    public String getTipo() {
        return "Funcionário";
    }

    public void trabalhar() {
        System.out.println(getNome() + " está trabalhando.");
    }
}
