package Tareas_de_clase;


public class Ejemplo6 {
public static void main(String[] args) {
	
	int numerador=1;
	int denominador=0;

	try {
		divide(numerador,denominador);
	}catch (ArithmeticException e) {
		System.out.println("Division por cero!!");
	}
	}
	static void divide(int a, int b)throws ArithmeticException{
	int c;
	c=a/b;
	
	System.out.println("a/b="+c);
	}
}
