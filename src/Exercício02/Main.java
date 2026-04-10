package Exercício02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Retangulo[] retangulo = new Retangulo[2];
        double base, altura;

        for (int i=0; i< retangulo.length; i++){
            System.out.println("Retângulo " + (i+1));
            System.out.print("Digite a medida da base ----> ");
            base = entrada.nextDouble();
            System.out.print("Digite a medida da altura ----> ");
            altura = entrada.nextDouble();
            retangulo[i] = new Retangulo(base, altura);
            System.out.println("");
        }

        for (int i=0; i<retangulo.length; i++){
            System.out.println("Retângulo " + (i+1));
            System.out.println("Área: " + retangulo[i].calcularArea());
            System.out.println("Perimetro: " + retangulo[i].calcularPerimetro());
            System.out.println("");
        }
    }
}
