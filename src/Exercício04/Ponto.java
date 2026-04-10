package Exercício04;

public class Ponto {


        double distancia;

        public Ponto(double distancia) {
            this.distancia = distancia;
        }

        public double conversaoMilhas(){
            return distancia*0.000621371;
        }

        public double convesaoPes(){
            return distancia*3.28084;
        }

}
