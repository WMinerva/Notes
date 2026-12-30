package Matematica;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese las cordenadas del primer punto");
        double x1 = teclado.nextDouble();
        double y1 = teclado.nextDouble();
        Punto p1 = new Punto(x1, y1);

        System.out.println("Ingrese las cordenadas del segundo punto");
        double x2 = teclado.nextDouble();
        double y2 = teclado.nextDouble();
        Punto p2 = new Punto(x2, y2);

        CalculoGeometrico geometrico = new CalculoGeometrico();
        CalculoAritmetico aritmetico = new CalculoAritmetico();

        int opcion = 0;

        while (opcion != 3) {
            System.out.println("Calculos geometricos y aritmeticos");
            System.out.println("1. Pendiente");
            System.out.println("2. Arcotangente de X");
            System.out.println("3. Salir");
            System.out.println("Elija una opcion");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("La pendiente es: " + geometrico.calcularPendiente(p1, p2));
                    break;
                case 2:

                    double radianes = aritmetico.calcularArcoTangente(geometrico.calcularPendiente(p1, p2), 100);
                    double grados = Math.toDegrees(radianes);

                    System.out.println("El arcotangente de X en radianes : " + radianes);
                    System.out.println("El arcotangente de X en grados : " + grados);
                    break;

                default:
                    break;
            }

        }

    }
}
