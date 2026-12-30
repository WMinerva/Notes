package Matematica;

public class CalculoGeometrico {

    public double calcularPendiente(Punto p1, Punto p2){
        return (p2.getY() - p1.getY()) / (p2.getX() - p1.getX());
    }
    
    public Punto calcularPuntoMedio (Punto p1, Punto p2){
        double pmX = (p1.getX() + p2.getX()) /2;
        double pmY = (p1.getY() + p2.getY()) /2;

        Punto medio = new Punto(pmX, pmY);

        return medio;

    } 
    public double calcularDistancia (Punto p1, Punto p2){

        return Math.sqrt(Math.pow(p2.getX() - p1.getX(), 2) + Math.pow(p2.getY() - p1.getY(), 2));
    }

}
