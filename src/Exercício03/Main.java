package Exercício03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double celsius;

        System.out.print("Digite a temperatura em celsius ----> ");
        celsius = entrada.nextDouble();

        Temperatura temperatura = new Temperatura(celsius);

        System.out.println("----------------------- Conversões ----------------------");
        System.out.println("Temperatura em celsius ----> " + temperatura.celsius);
        System.out.println("Temperatura em fahrenheit ----> " + temperatura.fahrenheit());
        System.out.println("Temperatura em kelvin ----> " + temperatura.kelvin());

    }
}
