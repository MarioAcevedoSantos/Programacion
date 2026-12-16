package U3_Arrays;

import java.util.Scanner;

public class Act_3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int [] numero;
		int sumPositivo=0;
		int sumNegativo=0;
		int cantNumeros;
		
		int contPositivos=0;
		int contNegativos=0;
		int contCeros=0;
		
		double mediaPositivo=0;
		double mediaNegativo=0;
		
		System.out.println("Introduce un numero: ");
		cantNumeros=sc.nextInt();
		numero = new int [cantNumeros];
		
		for(int i=0;i<numero.length;i++) {
			System.out.println("Introduce un numero: ");
			numero[i]=sc.nextInt();
		}
		for(int i=0;i<numero.length;i++) {
			if(numero[i]>0) {
				contPositivos++;
				sumPositivo+=numero[i];
			}else if(numero[i]<0) {
				contNegativos++;
				sumNegativo+=numero[i];
			}else {
				contCeros++;
			}
		}
			if(contPositivos>0) {
				mediaPositivo=(double)sumPositivo/contPositivos;	
			}
			if(contNegativos>0) {
				mediaNegativo=(double)sumNegativo/contNegativos;
			}
			System.out.println("La media de los positivos es: "+mediaPositivo);
			System.out.println("La media de los negativos es: "+mediaNegativo);
			System.out.println("Los ceros que hay son: "+contCeros);
		}
	}

