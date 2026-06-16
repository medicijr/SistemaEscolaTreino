package br.com.escola;

import br.com.escola.model.Aluno;
import br.com.escola.model.Professor;
import br.com.escola.model.Turma;

public class Main {

    public static void main(String[] args) {
        Professor professor = new Professor("Fabio", 48, "Fabio@gmail.com", "Matematica");

        Turma turma = new Turma("Turma A", professor);

        Aluno aluno1 = new Aluno("Pedro", 17, "Pedro@gmail.com", "123456", 6, 4, 8);
        Aluno aluno2 = new Aluno("Julia", 16, "Julia@gmail.com", "654321", 8, 9, 7);
        Aluno aluno3 = new Aluno("Matheus", 18, "Matheus@gmail.com", "234151", 2, 1, 7);
        Aluno aluno4 = new Aluno("Fernando", 28, "Fernando@gmail.com", "291030", 6, 4, 3);

        turma.adicionarAluno(aluno1);
        turma.adicionarAluno(aluno2);
        turma.adicionarAluno(aluno3);
        turma.adicionarAluno(aluno4);

        professor.ensinar();

        turma.listaAlunos();

    }
}
