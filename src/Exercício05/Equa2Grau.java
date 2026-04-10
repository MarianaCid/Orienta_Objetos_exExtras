package Exercício05;

import java.text.DecimalFormat;

public class Equa2Grau {
    double a;
    double b;
    double c;


    public Equa2Grau(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public String calcularRaiz(){
        DecimalFormat fMoeda = new  DecimalFormat("0.00");
        double delta;
        double[] raiz = new double[2];
        String aux = "";

        delta = calcularDelta();
        if (delta<0){
            aux = "A equação não tem raiz real";
        }else {
            raiz[0] = (-b + Math.sqrt(delta)) / (2*a);
            raiz[1] = (-b - Math.sqrt(delta)) / (2*a);
            aux += "x1 = " + (raiz[0] + "\n");
            aux += "x2 = " + (raiz[1] + "\n");
        }
            return aux;
        }

    public double calcularDelta(){
        return (b*b-4*a*c);
    }

    }



