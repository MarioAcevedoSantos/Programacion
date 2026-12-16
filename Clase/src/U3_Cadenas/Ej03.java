package U3_Cadenas;

import java.util.Scanner;

public class Ej03 {
public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Introduce una frase: ");
	        String frase = sc.nextLine();

	        if (frase.length() == 0) {
	            System.out.println("La frase está vacía.");
	        } else {
	            int centro = frase.length() / 2;
	            char caracter = frase.charAt(centro);

	            if (caracter == ' ') {
	                System.out.println("El carácter central es un espacio.");
	            } else {
	                System.out.println("El carácter central no es un espacio, es '" + caracter + "'.");
	            }
	        }
	        sc.close();
	
}
}
