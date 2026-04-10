package Exercício01;

import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner entrada = new Scanner(System.in);
        Bicicleta[] bicicleta = new Bicicleta[2];
        String cor;
        int numeroMarcha;
        double valor;

        for (int i = 0; i < bicicleta.length; i++) {
            System.out.println("Bicicleta " + (i+1));
            System.out.print("Digite a cor ----> ");
            cor = entrada.next();
            System.out.print("Digite o número de marcha ----> ");
            numeroMarcha = entrada.nextInt();
            System.out.print("Digite o valor ----> ");
            valor = entrada.nextDouble();
            bicicleta[i] = new Bicicleta(cor, numeroMarcha, valor);
            System.out.println("");
        }

        for (int i=0; i< bicicleta.length; i++){
            Bicicleta b = bicicleta[i];
            System.out.println("Bicicleta " + (i+1));
            System.out.println(b.getDados());
        }
    }
}
