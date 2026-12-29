package U1_Tarea5;

import java.util.Scanner;

public class Ejercicio_5_1 {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	
	int num1;
	
	System.out.println("Introduce un numero entero: ");
	num1=sc.nextInt();
	
	if (num1>0) {
		System.out.println("El numero es positivo");
	}else {
		System.out.println("El numero es negativo");
	}
	
	sc.close();
}
}
