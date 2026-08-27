package model;

public class Administrador extends Funcionario {
    public Administrador(String nome, String cpf, String email, double salario) {
        super(nome, cpf, email, salario);
    }

    @Override
    public String getTipo() {
        return "Administrador";
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() * 1.20;
    }

    public void aprovarDesconto() {
        System.out.println("Desconto aprovado.");
    }
}
