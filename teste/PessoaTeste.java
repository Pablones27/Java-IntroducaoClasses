package Introducao_classes.teste;

import Introducao_classes.Dominio.Pessoa;

public class PessoaTeste {
    public static void main(String[] args) {
        Pessoa estudante = new Pessoa();
        estudante.idade = 20;
        estudante.nome = "Cleber";
        estudante.sexo = 'M';
        
        System.out.println("Nome: " + estudante.nome);
        System.out.println("Idade: " + estudante.idade);
        System.out.println("Sexo: " + estudante.sexo);
    }
}
