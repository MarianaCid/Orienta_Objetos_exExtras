package Exercício01;

import java.text.DecimalFormat;

public class Bicicleta {
    String cor;
    int numeroMarcha;
    double valor;


    public Bicicleta(String cor, int numeroMarcha, double valor) {
        this.cor = cor;
        this.numeroMarcha = numeroMarcha;
        this.valor = valor;
    }

    public String getDados(){
        DecimalFormat fMoeda = new DecimalFormat("0.00");
        String aux = "";
        aux += "Cor " + cor + "\n";
        aux += "Número de Marchas " + numeroMarcha + "\n";
        aux += "Valor " + fMoeda.format(valor) + "\n";

        return aux;
    }
}


