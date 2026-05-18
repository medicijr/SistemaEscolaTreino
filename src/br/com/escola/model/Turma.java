package br.com.escola.model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String nome;
    private List<Aluno> alunos;
    private Professor professor;

    public Turma(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;
        this.alunos = new ArrayList<>();
    }
    public void adicionarAluno (Aluno aluno){
        alunos.add(aluno);
    }
    public void listaAlunos(){
        System.out.println("Turma: " +nome);
        System.out.println("Professor: " +professor.getNome());

        for (Aluno aluno : alunos){
            aluno.apresentar();
            System.out.println("Media: " + String.format("%.2f", aluno.calcularMedia()));
            System.out.println("----------------------------------");
        }
    }
}
