package view;

import java.util.Scanner;

import controller.CursoController;
import model.Aluno;
import model.Professor;

public class CursoView {
    //Instanciação obj de Professor
    Professor jp = new Professor("João Pereira", "123.456", "10/10/1910", 15000.00);
    
    //Instanciação obj de CursoController
    CursoController cursoJava = new CursoController("Programação Java", jp);


    // Atributos - públicos //
    public int operacao;
    public boolean continuar = true;
    public Scanner sc = new Scanner(System.in);


    // Métodos Públicos //
    public void menu(){
        while (continuar) {
            System.out.println("==Gerenciamento de Curso==");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Informação do Curso");
            System.out.println("3. Lançar Nota dos Alunos");
            System.out.println("4. Status da Turma");
            System.out.println("5. Sair");
            System.out.println("==Escolha Opção Desejada==");
            operacao = sc.nextInt();
            clearConsole();
            switch (operacao) {
                case 1:
                    Aluno aluno = cadastrarAluno();
                    cursoJava.adicionarAluno(aluno);
                    break;
                case 2:
                    cursoJava.infoCurso();//exibir info
                    break;
                case 3:
                    cursoJava.notaAlunos();//inserir nota
                    break;
                case 4:
                     cursoJava.statusTurma();//mostrar turma e nota por aluno
                    break;
                case 5:
                    System.out.println("Saindo...");
                    continuar = false;
                    break;
                default:
                    System.out.println("Informe um Opção Válida");
                    break;
            }
        }
    }

    public static void clearConsole() {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                Runtime.getRuntime().exec("clear");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Métodos Privados //
    private Aluno cadastrarAluno() {
        System.out.println("Digite o nome do aluno");
        String nome = sc.next();
        System.out.println("Informe o CPF do aluno");
        String cpf = sc.next();
        System.out.println("Informe a data de nascimento do aluno");
        String dataNasc = sc.next();
        System.out.println("Informe a matricula do aluno");
        String matricula = sc.next();
        return new Aluno(nome, cpf, dataNasc, matricula);
    }
    
}
