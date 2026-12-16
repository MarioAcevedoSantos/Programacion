package U3_Arrays;

import java.util.Scanner;

public class Act_9 {
	public static void main(String[] args) {
//	Actividad 9: Definir una función que tome como parámetros dos tablas, la primera con 6 números de una apuesta de la primitiva, 
//	y la segunda con los 6 números de la combinación ganadora. La función devolverá el número de aciertos.
		 Scanner sc = new Scanner(System.in);

	        int[] numero_apuesta = new int[6];
	        int[] numero_loteria = new int[6];


	        for (int i = 0; i < numero_apuesta.length; i++) {
	            System.out.println("Introduce tu apuesta:");
	            numero_apuesta[i] = sc.nextInt();
	        }

	        for (int i = 0; i < numero_loteria.length; i++) {
	            numero_loteria[i] = (int) (Math.random() * 49) + 1;
	        }


	        int aciertos = loteria(numero_apuesta, numero_loteria);

	        System.out.println("Número de aciertos: " + aciertos);

	        sc.close();
	    }

	    public static int loteria(int[] numero_apuesta, int[] numero_ganador) {

	        int aciertos = 0;

	        for (int i = 0; i < numero_apuesta.length; i++) {

	            for (int j = 0; j < numero_ganador.length; j++) {

	                if (numero_apuesta[i] == numero_ganador[j]) {
	                    aciertos++;
	                }

	            }
	        }

	        return aciertos;
	    }
	}