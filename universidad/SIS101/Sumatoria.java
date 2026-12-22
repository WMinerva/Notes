import java.util.Scanner;

public class Sumatoria {
    private int n;

    public Sumatoria(int n) {
        this.n = n;
    }

    public Double cacularSumatoria() {
        double suma = 0;

        for (int i = 1; i <= n; i++) {
            double valor = (Math.pow(i, 2) + 1) / (2 * i);
            suma = suma + valor;
        }
        return suma;

    }

    public String mostrarResultado() {
        return "Para n = " + n + " la sumatoria es: " + String.format("%.2f", cacularSumatoria());
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese el valor de n: ");
        int n = teclado.nextInt();
        Sumatoria expresionSumatoria = new Sumatoria(n);
        System.out.println(expresionSumatoria.mostrarResultado());
    }
}
