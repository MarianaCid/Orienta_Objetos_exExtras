package Exercício07;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Triangulo[] triangulo = new Triangulo[2];
        int a, b, c;

        for (int i=0; i< triangulo.length; i++){
            System.out.println("Triângulo " + (i+1));
            System.out.print("Lado 1 -----> ");
            a = entrada.nextInt();
            System.out.print("Lado 2 -----> ");
            b = entrada.nextInt();
            System.out.print("Lado 3 -----> ");
            c = entrada.nextInt();
            if (validar(a,b,c)){
                triangulo[i] = new Triangulo(a,b,c);
            }else {
                System.out.println("Os valores informados não formam um triângulo");
            }
            System.out.println("");
        }

        for (int i=0; i< triangulo.length; i++){
            System.out.println("Triângulo " + (i+1));
            System.out.println("área: " + triangulo[i].calcularArea());
            System.out.println("perimetro: " + triangulo[i].calcularPerimetro());
            System.out.println("centríde x: " + triangulo[i].centroideX());
            System.out.println("centríde y: " + triangulo[i].centroideY());
            System.out.println("");
        }
    }

    private static boolean validar(int a, int b, int c){
        if (a < b + c && b < a + c && c < a + b){
            return true;
        }else {
            return false;
        }
    }
}
