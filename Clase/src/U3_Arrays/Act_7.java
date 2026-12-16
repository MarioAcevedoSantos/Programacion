package U3_Arrays;

import java.util.Scanner;

public class Act_7 {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	
	int [][] notas = new int[3][5];
	int[] sumaTrimestres = new int[3]; 
	
	for (int i = 0; i < notas.length; i++) {
	    for (int j = 0; j < notas[i].length; j++) {
	        System.out.println("Indica la nota del alumno " + (j + 1) + " en el trimestre " + (i + 1));
	        notas[i][j] = sc.nextInt();
	        sumaTrimestres[i] += notas[i][j];
	    }
	}
	for(int i=0;i<sumaTrimestres.length;i++) {
		sumaTrimestres[i]/=notas[i].length;
		
	}
	
	System.out.println("La media del trimestre 1 es " +sumaTrimestres[0]);
	System.out.println("La media del trimestre 2 es " +sumaTrimestres[1]);
	System.out.println("La media del trimestre 3 es " +sumaTrimestres[2]);
	
}
}

