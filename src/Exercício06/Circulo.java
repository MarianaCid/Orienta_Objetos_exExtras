package Exercício06;

public class Circulo {
    double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double area(){
        return Math.PI * raio * raio;
    }

    public double perimetro(){
        return 2 * Math.PI * raio;
    }

    public void setRaio(double raio){
        this.raio=raio;
    }

    public double getRaio(){
        return raio;
    }
}
