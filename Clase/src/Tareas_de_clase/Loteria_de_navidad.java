package Tareas_de_clase;

import java.util.Random;
import java.util.Arrays;

public class Loteria_de_navidad {
public static void main(String[] args) {
	
	int [] numeroBoleto=new int [100000]; 
	int numPremio = 1807;


	String [][] premiosAsignados = new String [numPremio][2]; 
	for (int i = 0; i < premiosAsignados.length; i++) {	
		for (int j = 0; j < premiosAsignados.length; j++) {
			premiosAsignados[i][0]=numeroAleatorio(numeroBoleto);
		}
	}
	for (int i = 0; i < premiosAsignados.length; i++) {
		for (int j = 0; j < premiosAsignados.length; j++) {
			premiosAsignados[i][1]=premioGenerado(crearBomboPremios(numPremio), indicePremioGenerado(numPremio));
		}
	}

	for (int i = 0; i < premiosAsignados.length; i++) {	
			System.out.println("Numero-> "+premiosAsignados[i][0]+ " | PREMIO: "+premiosAsignados[i][1]);
		}
	 
}
public static String numeroAleatorio(int [] a) {
	Random numeroAleatorio= new Random();
	int numero  =  numeroAleatorio.nextInt(a.length);
	String numeroCadena=String.valueOf(numero);
	
	return numeroCadena;
}
public static String[] crearBomboPremios(int a) {
	String [] bomboPremios = new String[a];
	
	bomboPremios[0]="PRIMER PREMIO";
	bomboPremios[1]="SEGUNDO PREMIO";
	bomboPremios[2]="TERCER PREMIO";
    bomboPremios[3]="CUARTO PREMIO";
	bomboPremios[4]="QUINTO PREMIO";
	
	for (int i = 5;i<=12;i++) {
		bomboPremios[i]="QUINTO PREMIO";
	}
	for (int i = 13; i < a;i++) {
		bomboPremios[i]="pedrea";
	}
//	System.out.println("Bombo de premios creado...");
	return bomboPremios;
}
public static int indicePremioGenerado(int a) {
	Random premioAleatorio = new Random ();
	
	int premioGenerado = premioAleatorio.nextInt(a);
	
	return premioGenerado;
}
public static String premioGenerado(String[] a, int b){
	
	String premioGenerado=null;
	
	for (int i = 0; i < a.length; i++) {
		premioGenerado=a[b];
	}
	
	return premioGenerado;
}
}
