//subClasse de Pessoa
package model;

public class Aluno extends Pessoa {
    // Atributos - privados //
    private String matricula;
    private double nota;


    // Métodos Públicos //

    // Construtor
    public Aluno(String nome, String cpf, String dataNasc, String matricula) {
        super(nome, cpf, dataNasc); // já tem os atributos (nome, cpf, dataNasc) da SuperClasse Pessoa
        this.matricula = matricula;
    }


    public String getMatricula() {
        return matricula;
    }


    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }


    public double getNota() {
        return nota;
    }


    public void setNota(double nota) {
        this.nota = nota;
    }

    // Exibir Informações
    @Override //polimorfismo de classe
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Matrícula: " + matricula);
    }
}  