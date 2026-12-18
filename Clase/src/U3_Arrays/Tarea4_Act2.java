package U3_Arrays;
import java.util.Scanner;

public class Tarea4_Act2 {
public static void main(String[] args) {


        String[] palabras = {
            "casa", "azul", "verde", "orden",
            "morado", "bombilla", "bici", "rosa"
        };

        String[] colores = {
            "verde", "rojo", "azul", "amarillo",
            "naranja", "rosa", "negro", "blanco", "morado"
        };

        String[] resultado = new String[8];

        int posicion = 0;


        for (int i = 0; i < palabras.length; i++) {

            for (int j = 0; j < colores.length; j++) {

                if (palabras[i].equalsIgnoreCase(colores[j])) {
                    resultado[posicion] = palabras[i];
                    posicion++;
                    break;
                }
            }
        }

      
        for (int i = 0; i < palabras.length; i++) {

            boolean esColor = false;

            for (int j = 0; j < colores.length; j++) {

                if (palabras[i].equalsIgnoreCase(colores[j])) {
                    esColor = true;
                    break;
                }
            }

            if (!esColor) {
                resultado[posicion] = palabras[i];
                posicion++;
            }
        }

        System.out.println("Array original:");

        for (int i = 0; i < palabras.length; i++) {
            System.out.print("| " + i + " ");
        }
        System.out.println("|");

        for (int i = 0; i < palabras.length; i++) {
            System.out.print("| " + palabras[i] + " ");
        }
        System.out.println("|");

  
        System.out.println("\nArray resultado:");

        for (int i = 0; i < resultado.length; i++) {
            System.out.print("| " + i + " ");
        }
        System.out.println("|");

        for (int i = 0; i < resultado.length; i++) {
            System.out.print("| " + resultado[i] + " ");
        }
        System.out.println("|");
    }
}


