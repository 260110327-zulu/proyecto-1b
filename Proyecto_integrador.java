import java.util.Scanner;
public class Proyecto_integrador{
    public static void main(String args[]){
       Scanner sc = new Scanner(System.in);

       char repetir = 's';
       int n;
       double producto,cantidad,respuesta;
       boolean p,q,r;
       float x1,x2,y1,y2;

       while(repetir == 's' || repetir == 'S'){
       System.out.println("-----------------------------------------------------------------");
       System.out.println("-                                                               -");
       System.out.println("-                      PROYECTO INTEGRADOR                      -");
       System.out.println("-                                                               -");
       System.out.println("-               1. MODULO FINANCIERO-LOGICO                     -");
       System.out.println("-                                                               -");
       System.out.println("-               2. CALCULO GEOMETRICO-VECTORIAL                 -");
       System.out.println("-                                                               -");
       System.out.println("-----------------------------------------------------------------");
       System.out.print("\nOpcion Elegida: ");
       n = sc.nextInt();

       switch(n){
       case 1:

        System.out.println("#######################################################");
        System.out.println("#                                                     #");
        System.out.println("#      Opcion Elegida: 1. MODULO FINANCIERO-LOGICO    #");
        System.out.println("#                                                     #");
        System.out.println("#######################################################");
        System.out.println("\n-- Por favor escriba true si en verdadero y false si es falso --");
        System.out.print("\nEres estudiante acreditado? ");
        p = sc.nextBoolean();
        System.out.print("Tu producto es del catalogo educativo? ");
        q = sc.nextBoolean();
        System.out.print("\nEscriba el precio de tu producto: ");
        producto = sc.nextDouble();

        if(p == true && q == true){
            System.out.println("\nNo se te han aplicado impuestos!");
            System.out.println("Total: "+ producto);
        }else if(p == true && q == false ){
            cantidad = producto * 1.08;
            System.out.println("\nSe aplico el impueso del 8% ");
            System.out.println("El total es: "+ cantidad);
        }else if(p == false && q == true){
            cantidad = producto * 1.08;
            System.out.println("\nSe aplico el impuesto del 8% ");
            System.out.println("El total es: "+ cantidad);
        }else if(p == false && q == false){
            cantidad = producto * 1.16;
            System.out.println("\nSe aplico el impuesto del 16% ");
            System.out.printf("El total es: "+ cantidad);
        }else{
            System.out.println("\nporfavor digite lo que se le pide");
        }
       

       break;
       
       case 2:

        System.out.println("####################################################################");
        System.out.println("#                                                                  #");
        System.out.println("#     Opcion Elegida: 2. CALCULO GEOMETRICO-VECTORIAL              #");
        System.out.println("#                                                                  #");
        System.out.println("####################################################################");
        System.out.print("\nEscribe  el valor de X1: ");
        x1 = sc.nextFloat();
        System.out.print("Escribe  el valor de X2: ");
        x2 = sc.nextFloat();
        System.out.print("Escribe  el valor de Y1: ");
        y1 = sc.nextFloat();
        System.out.print("Escribe  el valor de Y2: ");
        y2 = sc.nextFloat();

        respuesta = Math.sqrt(Math.pow(x2 -  x1, 2)+(Math.pow(y1 - y2, 2)));
        System.out.print("El resultado de la distancia es: " + respuesta);




       break;

       default:
         System.out.println("La opcion no existe porfavor elija un numero del 1 al 2");
       break;

        }

        System.out.println("\nDesea repetir el programa? (s/n): ");
        repetir = sc.next().charAt(0);
  
  
       }

    }
}