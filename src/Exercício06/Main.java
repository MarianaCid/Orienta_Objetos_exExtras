package Exercício06;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Circulo[] circulo = new Circulo[2];
        double raio;

        for (int i=0; i<circulo.length; i++){
            System.out.println("Circulo " + (i+1));
            System.out.print("Digite o valor do raio ----> ");
            raio = entrada.nextDouble();
            System.out.println("");

            circulo[i] = new Circulo(raio);
        }

        for (int i=0; i<circulo.length; i++){
            System.out.println("área -----> " + circulo[i].area());
            System.out.println("perímetro -----> " + circulo[i].perimetro());
            System.out.println("");
        }
    }
}
