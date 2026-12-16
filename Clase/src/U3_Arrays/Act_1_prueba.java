package U3_Arrays;

import java.util.Scanner;

public class Act_1_prueba {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		double[] numeros = new double[5];

		for (int i = 0; i < numeros.length; i++) {
			System.out.print("Introduce numero " + (i + 1) + ":");
			numeros[i]=sc.nextDouble();
		}
		System.out.println("\nNumeros en orden introducido");
		for(int i=0;i<numeros.length;i++) {
			System.out.println(numeros[i]);
		}
		System.out.println("\nNumeros introducidos en orden inverso: ");
		for (int i=numeros.length - 1;i>=0;i--) {
			System.out.println(numeros[i]);
		}
	}
}
