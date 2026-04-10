package Exercício04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Ponto[] ponto = new Ponto[2];
        double distancia;


        for (int i = 0; i < ponto.length ; i++) {
            System.out.println("Distância " + (i+1));
            System.out.print("Digite a distância em metros ----> ");
            distancia = entrada.nextDouble();
            System.out.println("");

            ponto[i] = new Ponto(distancia);
        }

        for (int i=0; i< ponto.length; i++){
            System.out.println("Conversão " + (i+1));
            System.out.println("Distância em metros ----> " + ponto[i].distancia);
            System.out.println("Distância em milhas ----> " + ponto[i].conversaoMilhas());
            System.out.println("Distância em pes ----> " + ponto[i].convesaoPes());
            System.out.println("");
        }

    }
}
