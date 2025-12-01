package Introducao_classes.teste;

import Introducao_classes.Dominio.Carro;

public class CarroExercicio02 {
    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.ano = 2006;
        carro.nome = "Honda Civic";
        carro.modelo = "G8";

        System.out.println("Nome: " + carro.nome);
        System.out.println("Ano: " + carro.ano);
        System.out.println("Modelo: " + carro.modelo);
    }
}
