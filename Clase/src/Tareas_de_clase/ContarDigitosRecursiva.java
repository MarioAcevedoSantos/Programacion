package Tareas_de_clase;

public class ContarDigitosRecursiva {

	public static int Recursiva(int n) {
	
		if (n < 10) {
			return 1;
		}
		return 1 + Recursiva(n/10);
	}

	public static void main(String[] args) {

		System.out.println("Nº de digitos: "+Recursiva(123456));
	}

}
