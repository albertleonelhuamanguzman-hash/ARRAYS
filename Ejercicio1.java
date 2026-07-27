package ARRAYS;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] edades = new int[10];
        for (int i = 0; i < edades.length; i++) {
            System.out.print("Ingrese edad " + (i + 1) + ": ");
            edades[i] = sc.nextInt();
        }
        System.out.println("\nEdades registradas:");
        for (int i = 0; i < edades.length; i++) {
            System.out.print(edades[i] + " ");
        }
        sc.close();
    }
}