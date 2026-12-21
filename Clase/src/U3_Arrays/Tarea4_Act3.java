package U3_Arrays;

import java.util.Random;
import java.util.Scanner;

public class Tarea4_Act3 {
public static void main(String[] args) {

	  Scanner sc = new Scanner(System.in);
      Random rd = new Random();

      int[] mesas = new int[10];
      int personas;
      int mesaAsignada;
      boolean sentados;
      boolean compartir;

      // Rellenar las mesas aleatoriamente
      for (int i = 0; i < mesas.length; i++) {
          mesas[i] = rd.nextInt(5);
      }

      // Mostrar las mesas iniciales
      mostrarMesas(mesas);

      System.out.println("¿Cuántos son? (Introduzca -1 para salir del programa):");
      personas = sc.nextInt();

      while (personas != -1) {

          while (personas > 4 || personas < 1) {
              System.out.println("Lo siento, no admitimos grupos de "
                      + personas + ", haga grupos de 4 personas como máximo e intente de nuevo:");

              personas = sc.nextInt();

              if (personas == -1) {
                  break;
              }
          }

          if (personas == -1) {
              break;
          }

          sentados = false;
          compartir = false;
          mesaAsignada = -1;

          // Buscar primera mesa vacía
          for (int i = 0; i < mesas.length && !sentados; i++) {

              if (mesas[i] == 0) {
                  mesas[i] += personas;
                  sentados = true;
                  mesaAsignada = i;
              }
          }

          // Buscar mesa con espacio suficiente
          if (!sentados) {

              for (int j = 0; j < mesas.length && !sentados; j++) {

                  if (mesas[j] + personas <= 4) {
                      mesas[j] += personas;
                      sentados = true;
                      compartir = true;
                      mesaAsignada = j;
                  }
              }
          }

          // Mostrar resultado
          if (!sentados) {
              System.out.println("Lo siento, en estos momentos no queda sitio.");
          } else if (compartir) {
              System.out.println("Tendrán que compartir mesa. Por favor, siéntense en la mesa número "
                      + (mesaAsignada + 1) + ".");
          } else {
              System.out.println("Por favor, siéntense en la mesa número "
                      + (mesaAsignada + 1) + ".");
          }

          // Mostrar mesas actualizadas
          mostrarMesas(mesas);

          System.out.println("¿Cuántos son? (Introduzca -1 para salir del programa):");
          personas = sc.nextInt();
      }

      System.out.println("Restaurante cerrado.");
      sc.close();
  }

  // Método para mostrar las mesas
  public static void mostrarMesas(int[] mesas) {

      System.out.println();

      System.out.print("+------------");
      for (int i = 0; i < mesas.length; i++) {
          System.out.print("+-----");
      }
      System.out.println("+");

      System.out.printf("| %-10s |", "Mesa nº");

      for (int i = 0; i < mesas.length; i++) {
          System.out.printf("%3d |", i + 1);
      }

      System.out.println();

      System.out.print("+------------");
      for (int i = 0; i < mesas.length; i++) {
          System.out.print("+-----");
      }
      System.out.println("+");

      System.out.printf("| %-10s |", "Ocupación");

      for (int i = 0; i < mesas.length; i++) {
          System.out.printf("%3d |", mesas[i]);
      }

      System.out.println();

      System.out.print("+------------");
      for (int i = 0; i < mesas.length; i++) {
          System.out.print("+-----");
      }
      System.out.println("+");

      System.out.println();
  }
}