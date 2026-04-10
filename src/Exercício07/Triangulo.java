package Exercício07;

public class Triangulo {
   int a;
    int b;
    int c;


    public Triangulo(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double calcularArea(){
        double s, p;
        p = (a+b+c)/2;
        s= Math.sqrt(p * (p-a) * (p-b) * (p-c));
        return s;
    }

    public double calcularPerimetro(){
        return a+b+c;
    }

    public double centroideX(){
        double cx, lambda;
        lambda = calcularLambda();
        cx = (b+a*lambda)/3;
        return cx;
    }

    public double centroideY(){
        double cy, lambda;
        lambda = calcularLambda();
        cy = a/3 * Math.sqrt(1-lambda*lambda);
        return cy;
    }

    public double calcularLambda(){
        double lambda;
        lambda = (a*a + b*b - c*c)/(2*a*b);
        return lambda;
    }
}
