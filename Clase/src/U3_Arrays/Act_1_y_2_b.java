package U3_Arrays;

import java.util.Scanner;

public class Act_1_y_2_b {
public static void main(String[] args) {
	String [] nombres = new String [5];
	Scanner sc=new Scanner (System.in);

		
	
		//Introducir numeros
		for(int i=0;i<nombres.length;i++) {
		System.out.print("Introduce un nombre : ");
		nombres[i]=sc.next();
		
	}
		System.out.println("\nNombres con letra s");
		for(int i=0; i<nombres.length;i++) {
			if(nombres[i].contains("s")) {
				System.out.println(nombres[i]);
			}
		}
	
		
		sc.close();	
}

}
