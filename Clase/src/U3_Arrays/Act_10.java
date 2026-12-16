package U3_Arrays;

import java.util.Scanner;

public class Act_10 {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] tabla = new int[6];

        int impares = rellenaPares(tabla);

        System.out.println("Impares desechados: " + impares);

        System.out.println("Números pares guardados:");

        for (int i = 0; i < tabla.length; i++) {
            System.out.println(tabla[i]);
        }

        sc.close();
    }

    public static int rellenaPares(int[] tabla) {

        Scanner sc = new Scanner(System.in);

        int impares = 0;
        int i = 0;

        while (i < tabla.length) {

            System.out.println("Introduce un número:");
            int numero = sc.nextInt();

            if (numero % 2 == 0) {
                tabla[i] = numero;
                i++;
            } else {
                impares++;
            }
        }

        return impares;
    }
}

