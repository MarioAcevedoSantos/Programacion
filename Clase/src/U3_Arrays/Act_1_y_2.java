package U3_Arrays;

import java.util.Scanner;

public class Act_1_y_2 {
public static void main(String[] args) {
	double [] numeros = new double [5];
	
	Scanner sc=new Scanner (System.in);

	
	
		//Introducir numeros
		for(int i=0;i<numeros.length;i++) {
		System.out.print("Introduce numero "+ (i+1) + ": ");
		numeros[i]=sc.nextDouble();
		
	}
		//Mostrar numeros en orden introducido
		System.out.println("\nNumeros en el orden introducido");
		for(int i=0;i<numeros.length;i++) {
			System.out.println(numeros[i]);
		}
		System.out.println("\nNumeros en orden inverso: ");
		for (int i=numeros.length-1; i>=0; i--) {
			System.out.println(numeros[i]);
		}
		sc.close();	
}

}
