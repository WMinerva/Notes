import java.util.Scanner;

public class TrianguloRectangulo {

    private double catetoOpuesto;
    private double catetoAdyacente;

    public TrianguloRectangulo(double catetoOpu, double catetoAdy) {
        catetoOpuesto = catetoOpu;
        catetoAdyacente = catetoAdy;
    }

    public double calcularHipotenusa() {
        double sumaCatetos = Math.pow(catetoOpuesto, 2) + Math.pow(catetoAdyacente, 2);
        return Math.sqrt(sumaCatetos);
    }

    public String verResultado() {
        return "Para el cateto opuesto: " + catetoOpuesto + " y el cateto adyacente: " + catetoAdyacente
                + " la hipotenusa es: " + String.format("%.3f", calcularHipotenusa());
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese el cateto opuesto: ");
        double a = teclado.nextDouble();
        System.out.println("Ingrese el cateto adyacente: ");
        double b = teclado.nextDouble();

        TrianguloRectangulo triangulo = new TrianguloRectangulo(a, b);
        System.out.println(triangulo.verResultado());

    }

}
