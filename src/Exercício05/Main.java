package Exercício05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Equa2Grau[] equacao = new Equa2Grau[2];
        double a, b, c;

        for (int i = 0; i < equacao.length; i++) {
            System.out.println("a -----> ");
            a = entrada.nextDouble();
            if (a != 0) {
                System.out.println("b -----> ");
                b = entrada.nextDouble();
                System.out.println("c -----> ");
                c = entrada.nextDouble();
                equacao[i] = new Equa2Grau(a,b,c);
            }else {
                System.out.println("Não é uma equação de 2º grau");
            }
            System.out.println("");
        }

        for (int i=0; i< equacao.length; i++){
            System.out.println(equacao[i].calcularRaiz());
            System.out.println("");

        }
    }
}
