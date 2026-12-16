package U3_Cadenas;

import java.util.Scanner;

public class Ej01 {
	public static void main(String[] args) {
		
	String palabra1;
	String palabra2;
	
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Introduce la primera palabra: ");
	palabra1=sc.next().toLowerCase().toUpperCase();
	
	System.out.println("Introduce la segunda palabra: ");
	palabra2=sc.next().toUpperCase().toLowerCase();

	sc.close();
	
	boolean comprueba;
	
	comprueba=palabra1.compareTo(palabra2)>0;
	System.out.println(comprueba);
	comprueba=palabra1.compareTo(palabra2)<0;
	System.out.println(comprueba);
	

	}
}
