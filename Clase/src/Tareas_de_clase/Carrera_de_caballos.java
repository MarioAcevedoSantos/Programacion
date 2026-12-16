package Tareas_de_clase;

import java.util.Random;
import java.util.Scanner;
public class Carrera_de_caballos {


    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] caballos = {"Rayo", "Pegaso", "Trueno", "Relampago", "Tornado"};

        int[] posiciones = new int[5];

        double[] apuestas = new double[5];

        // REALIZAR APUESTAS
        System.out.println("===== APUESTAS =====");

        double totalApostado = realizarApuestas(sc, caballos, apuestas);

        System.out.println("Total apostado: " + totalApostado + " euros");

        // COMIENZA LA CARRERA
        System.out.println("\n===== CARRERA DE CABALLOS =====");

        int rondas = 0;
        boolean carreraTerminada = false;

        do {

            rondas++;

            System.out.println("\nRonda " + rondas);

            for (int i = 0; i < caballos.length; i++) {

                int avance = random.nextInt(3) + 1;

                posiciones[i] += avance;

                System.out.print(caballos[i] + " : ");

                for (int j = 0; j < posiciones[i]; j++) {
                    System.out.print("#");
                }

                System.out.println();

                if (posiciones[i] >= 20) {
                    carreraTerminada = true;
                }
            }

            if (!carreraTerminada) {
                System.out.println("Pulsa Enter para continuar...");
                sc.nextLine();
                sc.nextLine();
            }

        } while (!carreraTerminada);

        // BUSCAR GANADOR
        int ganador = 0;

        for (int i = 0; i < posiciones.length; i++) {
            if (posiciones[i] >= 20) {
                ganador = i;
            }
        }
        double premio = apuestas[ganador] * 3;

        double beneficio = premio - totalApostado;


        System.out.println("\n¡La carrera ha terminado!");
        System.out.println("Ganador: " + caballos[ganador]);
        System.out.println("Rondas disputadas: " + rondas);
        System.out.println("\n===== RESULTADO DE LAS APUESTAS =====");

        System.out.println("Total apostado: " + totalApostado + " €");
        System.out.println("Premio obtenido: " + premio + " €");
        System.out.println("Beneficio neto: " + beneficio + " €");

        sc.close();
    }
    public static double realizarApuestas(Scanner sc,String[] caballos,double[] apuestas) {
    	double total = 0;
        double cantidad;
        char respuesta;
        int caballo;

        do {

            System.out.println("Elige un caballo:");

            for (int i = 0; i < caballos.length; i++) {
                System.out.println((i + 1) + ". " + caballos[i]);
            }

            System.out.println("Introduce el numero del caballo:");
            caballo = sc.nextInt();

            System.out.println("Introduce la cantidad a apostar:");
            cantidad = sc.nextDouble();

            if (total + cantidad > 20 || cantidad <= 0) {

                System.out.println("Apuesta no valida. Maximo 20 euros.");

            } else if (caballo >= 1 && caballo <= caballos.length) {

                apuestas[caballo - 1] += cantidad;
                total += cantidad;

            } else {

                System.out.println("Caballo no valido.");

            }

            System.out.println("Total apostado: " + total + " euros");
            System.out.println("Quieres seguir apostando (S/N):");
            respuesta = sc.next().charAt(0);

        } while ((respuesta == 'S' || respuesta == 's') && total < 20);

        return total;
    }
}
