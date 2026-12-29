package U1;

import java.util.Scanner;

public class Actividad_4_2 {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	System.out.println("=====================EJ de entero a decimal======================");
	int nota1;
	int nota2;
	double media;
	
	System.out.println("Introduce la primera nota");
	nota1=sc.nextInt();
	
	System.out.println("Introduce la segunda nota");
	nota2=sc.nextInt();
	
	media = (double)(nota1+nota2)/(2);
	
	System.out.println("La nota media es: "+media);
	System.out.println("=====================EJ de entero a decimal======================");
	System.out.println("\n=====================EJ de decimal a entero======================");

	double nota3;
	double nota4;
	double nota5;
	int media2;
	
	System.out.println("Introduce la primera nota");
	nota3 = sc.nextDouble();
	System.out.println("Introduce la segunda nota");
	nota4 = sc.nextDouble();
	System.out.println("Introduce la tercera nota");
	nota5 = sc.nextDouble();
	
	media2=(int)(nota3+nota4+nota5)/(3);
	
	System.out.println("La nota media es: "+media2);
	sc.close();
}
}
