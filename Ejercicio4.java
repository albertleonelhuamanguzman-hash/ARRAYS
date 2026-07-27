package ARRAYS;
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese nota del estudiante " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }
        System.out.print("Notas originales: ");
        for (double n : notas) System.out.print(n + " ");
        System.out.println();

        double[] copia = Arrays.copyOf(notas, notas.length);
        Arrays.sort(copia);
        System.out.print("Notas ordenadas (menor a mayor): ");
        for (double n : copia) System.out.print(n + " ");
        System.out.println();
        System.out.println("Nota más alta: " + copia[copia.length - 1]);
        System.out.println("Nota más baja: " + copia[0]);
        sc.close();
    }
}