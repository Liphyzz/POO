// subClasse de Pessoa
package model;

public class Professor extends Pessoa {
    // Atributos - privados //
    private double salario;


    // Métodos Públicos //

    // Construtor
    public Professor(String nome, String cpf, String dataNasc, double salario) {
        super(nome, cpf, dataNasc); // já tem os atributos (nome, cpf, dataNasc) da SuperClasse Pessoa
        this.salario = salario;
    }

    // Getters e Setters
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

    // Exibir Informações
    @Override //polimorfismo de classe
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Salário: R$" + salario);
    }
}