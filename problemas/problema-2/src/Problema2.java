import java.util.Scanner;

/*
 * Propósito:
 * Calcular la distancia entre dos puntos de un plano cartesiano
 * utilizando sus coordenadas (x1, y1) y (x2, y2).
 *
 * Entradas:
 * - Coordenada X del primer punto.
 * - Coordenada Y del primer punto.
 * - Coordenada X del segundo punto.
 * - Coordenada Y del segundo punto.
 *
 * Salida:
 * - Distancia entre los dos puntos.
 */
public class Problema2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double x1;
        double y1;
        double x2;
        double y2;
        double distancia;

        System.out.println("MODULO GEOMETRICO-VECTORIAL");

        System.out.print("Escribe el valor de X1: ");
        x1 = sc.nextDouble();

        System.out.print("Escribe el valor de Y1: ");
        y1 = sc.nextDouble();

        System.out.print("Escribe el valor de X2: ");
        x2 = sc.nextDouble();

        System.out.print("Escribe el valor de Y2: ");
        y2 = sc.nextDouble();

        distancia = Math.sqrt(
            Math.pow(x2 - x1, 2) +
            Math.pow(y2 - y1, 2)
        );

        System.out.println("La distancia entre los dos puntos es: " + distancia);

        sc.close();
    }
}