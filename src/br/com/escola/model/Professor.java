package br.com.escola.model;

public class Professor extends Pessoa{
    private String disciplina;

    public Professor(String nome, int idade, String email, String disciplina) {
        super(nome, idade, email);
        this.disciplina = disciplina;
    }
    public void ensinar (){
        System.out.println("Prof. "+ getNome() + " esta ensinando "+ disciplina);
    }
}
