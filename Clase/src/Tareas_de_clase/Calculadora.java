package Tareas_de_clase;

import java.util.Scanner;

class RestaMenor extends Exception {
    public RestaMenor(String mensaje) {
        super(mensaje);
    }
}

class DivisionPorCero extends Exception {
    public DivisionPorCero(String mensaje) {
        super(mensaje);
    }
}

public class Calculadora {

    public static int Suma(int a, int b) {
        return a + b;
    }

    public static int Resta(int a, int b) throws RestaMenor {
        if (b > a) {
            throw new RestaMenor("el segundo numero es mayor que el primero");
        }
        return a - b;
    }

    public static int Multiplicacion(int a, int b) {
        return a * b;
    }

    public static int Division(int a, int b) throws DivisionPorCero {
        if (b == 0) {
            throw new DivisionPorCero("no se puede dividir entre cero");
        }
        return a / b;
    }

    public static void main(String[] args) {

        int a = 0;
        int b = 0;
        int Seleccion;

        Scanner sc = new Scanner(System.in);

        System.out.println("-------MENU---------");
        System.out.println("1.Suma");
        System.out.println("2.Resta");
        System.out.println("3.Multiplicacion");
        System.out.println("4.Division");
        Seleccion = sc.nextInt();

        System.out.println("Introduce los numeros");
        a = sc.nextInt();
        b = sc.nextInt();

        switch (Seleccion) {
            case 1:
                System.out.println("Resultado: " + Suma(a, b));
                break;
            case 2:
                try {
                    System.out.println("Resultado: " + Resta(a, b));
                } catch (RestaMenor e) {
                    System.out.println("operacion no valida: " + e.getMessage());
                }
                break;
            case 3:
                System.out.println("Resultado: " + Multiplicacion(a, b));
                break;
            case 4:
                try {
                    System.out.println("Resultado: " + Division(a, b));
                } catch (DivisionPorCero e) {
                    System.out.println("operacion no valida: " + e.getMessage());
                }
                break;
            default:
                System.out.println("Opcion no valida");
        }

        sc.close();
    }
}
