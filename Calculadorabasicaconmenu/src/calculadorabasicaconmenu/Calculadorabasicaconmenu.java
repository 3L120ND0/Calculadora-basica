
package calculadorabasicaconmenu;
import java.util.Scanner;

public class Calculadorabasicaconmenu {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int opcion;
      double num1, num2, resultado;
      char continuar;
      
      do{
          System.out.println("=== Calculadora Basica ===");
          System.out.println("1. Suma");
          System.out.println("2. Resta");
          System.out.println("3. Multiplicacion");
          System.out.println("4. Division");
          System.out.println("Elija una opcion: ");
          opcion = sc.nextInt();
          
          System.out.println("Ingrese el primer numero: ");
          num1 = sc.nextDouble();
          System.out.println("Ingrese el segundo numero: ");
          num2 = sc.nextDouble();
          
          if (opcion == 1) {
              resultado = num1 + num2;
              System.out.println("Resultado de la suma: " + resultado);
          } else if (opcion == 2) {
              resultado = num1 - num2;
              System.out.println("Resultado de la resta: " + resultado);
          } else if (opcion == 3) {
               resultado = num1 - num2;
              System.out.println("Resultado de la multiplicacion: " + resultado);
          } else if (opcion == 4) {
              if (num2 != 0) {
                  resultado = num1 - num2;
              System.out.println("Resultado de la division: " + resultado);
              } else {
                  System.out.println("Error: no se puede dividir entre cero.");
              }
              } else { 
                  System.out.println("Opcion invalida. " );
              }
              System.out.println("¿Deseas continuar? (s/n): " );
              continuar = sc.next().charAt(0);
              
          } while (continuar == 's' || continuar == 'S');
          
          System.out.println("Programa finalizado ");
          sc.close();
    }
}


