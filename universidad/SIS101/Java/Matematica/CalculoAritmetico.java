package Matematica;

public class CalculoAritmetico {

    public int calcularMCD(int a, int b) {
        int absA = Math.abs(a);
        int absB = Math.abs(b);

        while (absB != 0) {
            int residuo = absA % absB;
            absA = absB;
            absB = residuo;
        }

        return absA;
    }

    public boolean esPrimo(int n) {

        boolean primo = true;

        if (n <= 1) {
            primo = false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    primo = false;
                    break;
                }
            }

        }

        return primo;
    }

    public double calcularArcoTangente(double x, int n) {
        double suma = 0.0;
        int signo = 1;

        if ((x >= -1) && (x <= 1)) {
            for (int i = 0; i < n; i++) {
                int exponente = (2 * i) + 1;
                suma += signo * (Math.pow(x, exponente) / exponente);
                signo = signo * (-1);
            }

        } else {
            System.out.println("X no esta dentro el rango permitido");
        }
        return suma;

    }

}
