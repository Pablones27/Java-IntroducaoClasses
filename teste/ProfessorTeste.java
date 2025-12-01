package Introducao_classes.teste;
import java.util.Scanner;

import Introducao_classes.Dominio.Professor;

public class ProfessorTeste {
    public static void main(String[] args) {
        Professor professor = new Professor();

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome do professor: ");
        professor.nome = sc.nextLine();

        System.out.println("Digite a matéria ministrada por esse professor: ");
        professor.materiaMinistrada = sc.nextLine();

        System.out.println("Digite a idade do professor: ");
        professor.idade = sc.nextInt();

        System.out.println("Digite o sexo do professor (M/F): ");
        professor.sexo = sc.next().charAt(0);

        System.out.println("------------------------------------------");


        System.out.println("Nome: " +professor.nome);
        System.out.println("Materia ministrada: " + professor.materiaMinistrada);
        System.out.println("Idade: " +professor.idade);
        System.out.println("Sexo: " + professor.sexo);

        sc.close();
    }
}
