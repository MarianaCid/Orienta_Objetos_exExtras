package Exercício03;

public class Temperatura {
    double celsius;


    public Temperatura(double celsius) {
        this.celsius = celsius;
    }

    public double fahrenheit(){
        return (9.0/5.0)*celsius+32;
    }

    public double kelvin(){
        return celsius+273;
    }
}
