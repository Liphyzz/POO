package model;

// ENCAPSULAMENTO //
public abstract class Pessoa { 
    //Atributos - privados - só podem ser acessado pela classe, outras classes e métodos não conseguem acessar esses atributos
    private String nome;
    private String cpf;
    private String dataNasc;

    
    // Métodos Públicos //

    // Construtor
    public Pessoa(String nome, String cpf, String dataNasc) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNasc = dataNasc;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getdataNasc() {
        return dataNasc;
    }

    public void setdataNasc(String dataNasc) {
        this.dataNasc = dataNasc;
    }

    // Exibir Infomações
    public void exibirInfo(){
        System.out.println("Nome: "+nome);
        System.out.println("CPF: "+cpf);
    }

    
}
