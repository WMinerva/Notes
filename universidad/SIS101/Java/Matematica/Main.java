package Matematica;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CalculoAritmetico aritmetico = new CalculoAritmetico();
        CalculoGeometrico geometrico = new CalculoGeometrico();

        int opcion;

        do {
            System.out.println("Menu de opciones");
            System.out.println("1. Calcular MCD");
            System.out.println("2. Calcular distancia entre dos puntos");
            System.out.println("3. Verificar si un numero es primo");
            System.out.println("4. Salir");
            System.out.println("Ingrese una opcion:");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el primer numero:");
                    int a = sc.nextInt();
                    System.out.println("Ingrese el segundo numero:");
                    int b = sc.nextInt();
                    System.out.println("El MCD es: " + aritmetico.calcularMCD(a, b));
                    break;

                case 2:
                    System.out.println("Ingrese x1:");
                    double x1 = sc.nextDouble();
                    System.out.println("Ingrese y1:");
                    double y1 = sc.nextDouble();
                    System.out.println("Ingrese x2:");
                    double x2 = sc.nextDouble();
                    System.out.println("Ingrese y2:");
                    double y2 = sc.nextDouble();

                    Punto p1 = new Punto(x1, y1);
                    Punto p2 = new Punto(x2, y2);
                    System.out
                            .println("La distancia es: " + String.format("%.2f", geometrico.calcularDistancia(p1, p2)));
                    break;

                case 3:
                    System.out.println("Ingrese un numero:");
                    int n = sc.nextInt();
                    if (aritmetico.esPrimo(n)) {
                        System.out.println(n + " es primo");
                    } else {
                        System.out.println(n + " no es primo");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

            System.out.println();
        } while (opcion != 4);

    }
}
