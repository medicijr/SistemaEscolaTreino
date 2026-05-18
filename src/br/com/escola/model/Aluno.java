package br.com.escola.model;

public class Aluno extends Pessoa{
    private String matricula;
    private double nota1, nota2, nota3;

    public Aluno(String nome, int idade, String email, String matricula, double nota1, double nota2, double nota3) {
        super(nome, idade, email);
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }
    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Matricula: " + matricula);
    }
    public double calcularMedia (){
        if (nota1 > 10 || nota2 > 10 || nota3 > 10){
            throw new IllegalArgumentException("Nota nao pode ser maior que 10");
        }
        return (nota1 + nota2 + nota3) / 3;


    }
}
