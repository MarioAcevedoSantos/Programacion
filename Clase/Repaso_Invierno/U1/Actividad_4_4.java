package U1;

import java.util.Scanner;

public class Actividad_4_4 {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	
	double num1;
	
	System.out.println("Introduce un numero decimal: ");
	num1=sc.nextDouble();
	
	num1=(int)(num1);
	
	System.out.println(num1);
	sc.close();
}
}
