package U3_Cadenas;

import java.util.Scanner;

public class EJ02 {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        String palabra;
	        String frase = "";

	        System.out.print("Introduce una palabra: ");
	        palabra = sc.next();

	        while(!palabra.equalsIgnoreCase("fin")){
	        	
	        	if(frase.equals("")) {
	        		frase=palabra;
	        	}else {
	        		frase=frase + " " + palabra;
	        	}
	        	System.out.println("Introduce una palabra: ");
	        	palabra=sc.next();
	        }
	        System.out.println("Frase completa: "+frase);
	        sc.close();
	    }
	}
	