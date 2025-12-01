package Introducao_classes.teste;

import Introducao_classes.Dominio.Carro;

public class CarroExercicio {
    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.ano = 2011;
        carro.modelo = "GLX";
        carro.nome = "Citroen C3";

        System.out.println("Nome: " + carro.nome);
        System.out.println("Ano do veículo: " + carro.ano);
        System.out.println("Modelo: " + carro.modelo);
    }
}
