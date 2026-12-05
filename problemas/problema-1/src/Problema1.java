import java.util.Scanner;

/*
 * Propósito:
 * Calcular el precio final de un producto según las condiciones
 * de estudiante acreditado y producto del catálogo educativo.
 *
 * Entradas:
 * - Estado de estudiante acreditado (true/false).
 * - Pertenencia al catálogo educativo (true/false).
 * - Precio del producto.
 *
 * Salidas:
 * - Porcentaje de impuesto aplicado.
 * - Precio total del producto.
 */
public class Problema1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean estudiante;
        boolean productoEducativo;
        double precio;
        double total;

        System.out.println("MODULO FINANCIERO-LOGICO");

        System.out.print("Eres estudiante acreditado? (true/false): ");
        estudiante = sc.nextBoolean();

        System.out.print("Tu producto es del catalogo educativo? (true/false): ");
        productoEducativo = sc.nextBoolean();

        System.out.print("Escribe el precio de tu producto: ");
        precio = sc.nextDouble();

        if (estudiante && productoEducativo) {

            total = precio;

            System.out.println("No se aplicaron impuestos.");
            System.out.println("Impuesto aplicado: 0%");

        } else if (estudiante || productoEducativo) {

            total = precio * 1.08;

            System.out.println("Se aplico un impuesto del 8%.");
            System.out.println("Impuesto aplicado: 8%");

        } else {

            total = precio * 1.16;

            System.out.println("Se aplico un impuesto del 16%.");
            System.out.println("Impuesto aplicado: 16%");
        }

        System.out.println("Total: " + total);

        sc.close();
    }
}