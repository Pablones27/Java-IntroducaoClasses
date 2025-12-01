package Introducao_classes.teste;
import java.util.Scanner;

import Introducao_classes.Dominio.Pessoa;

public class PessoaTeste02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Pessoa usuario = new Pessoa();

        System.out.println("Digite seu nome: ");
        usuario.nome = sc.nextLine();

        System.out.println("Digite sua idade: ");
        usuario.idade = sc.nextInt();

        System.out.println("Digite o sexo: ");
        usuario.sexo = sc.next().charAt(0);

        System.out.println("--------------------");

        System.out.println("Nome: " + usuario.nome);
        System.out.println("Idade: " + usuario.idade);
        System.out.println("Sexo: " + usuario.sexo);

        sc.close();
    }
}
