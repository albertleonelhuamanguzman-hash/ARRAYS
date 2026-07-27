package ARRAYS;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] edades = new int[10];
        for (int i = 0; i < edades.length; i++) {
            System.out.print("Ingrese edad " + (i + 1) + ": ");
            edades[i] = sc.nextInt();
        }
        int mayor = edades[0];
        int menor = edades[0];
        int suma = 0;
        for (int e : edades) {
            if (e > mayor) mayor = e;
            if (e < menor) menor = e;
            suma += e;
        }
        double promedio = (double) suma / edades.length;
        System.out.println("Edad mayor: " + mayor);
        System.out.println("Edad menor: " + menor);
        System.out.println("Promedio: " + promedio);
        sc.close();
    }
}