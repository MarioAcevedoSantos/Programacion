package U1_Tarea5;

import java.util.Scanner;

public class Ejercicio_5_2 {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	int numero;
	
	System.out.println("Introduce el numero 12: ");
	numero=sc.nextInt();
		
		if (numero==12) {
			System.out.println("Numero correcto");
		}else {
			System.out.println("No es el numero correcto");

		}
	
		sc.close();
}
}
