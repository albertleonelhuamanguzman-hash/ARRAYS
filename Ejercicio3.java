package ARRAYS;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        int[] numeros = {5, 12, 8, 23, 7, 45, 3, 18, 9, 30, 22, 14, 6, 27, 11};
        Scanner sc = new Scanner(System.in);
        System.out.print("Número a buscar: ");
        int buscado = sc.nextInt();
        boolean encontrado = false;
        int posicion = -1;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                encontrado = true;
                posicion = i;
                break;
            }
        }
        if (encontrado) {
            System.out.println("El número fue encontrado en la posición " + posicion + ".");
        } else {
            System.out.println("No existe ese número.");
        }
        sc.close();
    }
}