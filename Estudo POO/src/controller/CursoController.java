package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Aluno;
import model.Professor;

public class CursoController { // classe que vai realizar a interação entre os modelos e a interface view
    // Atributos //
    private String nomeCurso;
    private Professor professor; //instanciar um obj da classe professor
    private List<Aluno> alunosList;


    // Construtor //
    public CursoController(String nomeCurso, Professor professor) {
        this.nomeCurso = nomeCurso;
        this.professor = professor;
        this.alunosList = new ArrayList<>(); //vetor de objetos Alunos
    } //na criação do curso, deve-se passar o nome do curso e o professor do curso


    // Métodos Públicos //

    //CRUD//
    // Adicionar um aluno (Create)
    public void adicionarAluno (Aluno aluno){
        alunosList.add(aluno);
    }

    // ExibirCurso(read)
    public void infoCurso(){
        System.out.println("Nome Curso: "+nomeCurso);
        System.out.println("Professor: "+professor.getNome());
        System.out.println("============================");
        //imprimir a lista de alunos
        for (Aluno aluno : alunosList) {
            System.out.println(aluno.getNome());
        }
        System.out.println("============================");
    }

    public void statusTurma(){
        System.out.println("Nome Curso: "+nomeCurso);
        System.out.println("Professor: "+professor.getNome());
        System.out.println("============================");
        //imprimir a lista de alunos
        for (Aluno aluno : alunosList) {
            System.out.println(aluno.getNome() + aluno.getNota());
        }
        System.out.println("============================");
    }

    //update (lançar notas)
    // lançar nota de aluno por aluno já cadastrado
    public void notaAlunos(){
        //colocar o scanner aqui
        Scanner sc = new Scanner(System.in);//ler o terminal
        for (Aluno aluno : alunosList) {
            System.out.println("Informe a Nota do Aluno "+aluno.getNome());
            aluno.setNota(sc.nextDouble());
        }
    }

    // Delete

}
