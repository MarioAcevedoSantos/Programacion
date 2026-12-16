package Tareas_de_clase;

class MiException extends Exception {
	public MiException(String mensaje) {
		super(mensaje);
	}
}


public class Ejemplo7 {
public static void main(String[] args) {
	try {
		throw new MiException("Te has quedado sin saldo");
	}catch(MiException e) {
		System.out.println(e.getMessage());
	}
}
}
