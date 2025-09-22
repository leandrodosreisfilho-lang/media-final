package br.senai.sp.jandira.ds1t.media_escolar.model;

import java.util.Scanner;

public class Calculador {

    String nomeDoAluno;
    double nota1;
    double nota2;
    double nota3;
    double nota4;
    double mediaDoAluno;

    public void coletarDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("*CALCULO DE MEDIA ESCOLAR*");
        System.out.println("*----------------------------*");


        System.out.print("Nome do aluno(a): ");
        nomeDoAluno = leitor.nextLine();

        System.out.print("Primeira nota:");
        nota1 = leitor.nextDouble();

        System.out.print("Segunda nota:");
        nota2 = leitor.nextDouble();

        System.out.print("Terceira nota:");
        nota3 = leitor.nextDouble();

        System.out.print("Quarta nota:");
        nota4 = leitor.nextDouble();

        calcularMedia();
        exibirNotaDoAluno();

    }

    public void calcularMedia(){
        mediaDoAluno = (nota1 + nota2 + nota3 + nota4) / 4.0;

    }

    public void exibirNotaDoAluno(){
        System.out.println("Media do aluno(a) é: " + mediaDoAluno);

        if (mediaDoAluno >= 5){
            System.out.println("Resultado: O(a) aluno(a): " + nomeDoAluno + " está aprovado(a)");

        } else if (mediaDoAluno < 3) {
            System.out.println("Resultado: O(a) aluno(a): " + nomeDoAluno + " está reprovado");

        } else {
            System.out.println("Resultado: O(a) aluno(a): " + nomeDoAluno + " está de recuperação");
        }

    }
}


