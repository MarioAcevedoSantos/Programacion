package Ejercicios_practicas;

import java.util.Scanner;

public class EJ1_buscar_nombre {
public static void main(String[] args) {
	
	Scanner sc = new Scanner (System.in);
	String [] nombres = {"", "", "","",""} ;
	
	
	for (int i = 0; i < nombres.length; i++) {
		System.out.println("Introduce el un nombre");
		nombres[i] = sc.next();
	}
}
}
