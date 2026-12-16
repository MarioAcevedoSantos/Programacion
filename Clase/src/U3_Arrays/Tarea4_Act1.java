package U3_Arrays;

import java.util.Random;
import java.util.Scanner;

public class Tarea4_Act1 {
public static void main(String[] args) {
	
	Scanner sc= new Scanner (System.in);
	int [] elementos = new int [100];
	Random r= new Random();
	
	
	for (int i=0;i<elementos.length;i++) {
		int numAleatorio= r.nextInt(501);
		elementos[i]=numAleatorio;
	}
	
	int maximo = elementos[0];
	int minimo = elementos[0];

	for(int i=0;i<elementos.length;i++) {
		System.out.print(" "+elementos[i]);
	}
	System.out.println("");
	System.out.println("¿Quieres destacar el numero maximo o el minimo?");
	System.out.println("1. Numero maximo");
	System.out.println("2. Numero minimo");
	
	int opcion = sc.nextInt();
	int destacado = 0;
	
	if (opcion == 1) {
	for (int i=0;i<elementos.length;i++) {
		if (elementos[i] == destacado) {
			maximo = elementos[i];
		}
	}
	destacado = maximo;
	}else if (opcion == 2){
	for (int i=0;i<elementos.length;i++) {
		if (elementos[i]<minimo) {
			minimo = elementos[i];
		}
	}
	destacado = minimo;
	}else {
		System.out.println("Operacion incorrecta");
	}
	for (int i=0;i<elementos.length;i++) {
		if (elementos[i] == destacado) {
			System.out.print("**" +elementos[i]+ "** ");
		}else {
			System.out.print(elementos[i]+ " ");
		}
	}
}
}
