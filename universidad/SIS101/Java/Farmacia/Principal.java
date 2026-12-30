package Farmacia;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        Producto p1 = new Producto("Paracetamol ", 4.0, 100);
        Producto p2 = new Producto("Aspirina ", 2.0, 50);

        Compra comp = new Compra(0.0);

        int opcion = 0;

        while (opcion != 3) {
            System.out.println(" Farmacia San Juan");
            System.out.println(
                    "1. " + p1.getNombre() + " Precio: " + p1.getPrecio() + " Existencia: " + p1.getExistencia());
            System.out.println(
                    "2. " + p2.getNombre() + " Precio: " + p2.getPrecio() + " Existencia: " + p2.getExistencia());
            System.out.println("3. Finalizar la compra");
            System.out.println("Elija una opcion ");

            opcion = teclado.nextInt();

            if (opcion == 1 || opcion == 2) {
                System.out.println("Ingrese la cantidad");
                int cantidad = teclado.nextInt();
                if (opcion == 1) {
                    comp.realizarCompra(p1, cantidad);
                } else if (opcion == 2) {
                    comp.realizarCompra(p2, cantidad);
                } else if (opcion != 3) {
                    System.out.println("opcion invalida");
                }

            }
        }

        System.out.println("Resumen compra");
        System.out.println("El total de la compra es: " + comp.getTotalCompra());

    }

}
