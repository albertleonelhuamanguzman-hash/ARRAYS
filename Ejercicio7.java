package ARRAYS;
import java.util.Random;

public class Ejercicio7 {
    public static void main(String[] args) {
        int[][] tablero = new int[5][5];
        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                tablero[i][j] = rand.nextInt(2);
            }
        }
        System.out.println("Tablero (1 = mina, 0 = vacío):");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
}