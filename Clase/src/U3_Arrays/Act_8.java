package U3_Arrays;

public class Act_8 {

	public static void main(String[] args) {

		int[][] tabla = new int[5][5];

		for (int i = 0; i < tabla.length; i++) {
			System.out.println();
			for (int j = 0; j < tabla[i].length; j++) {
				tabla[i][j] = i + j;
				System.out.print(tabla[i][j] + " ");

			}

		}

	}
}
