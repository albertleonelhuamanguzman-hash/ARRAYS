package ARRAYS;
import java.util.Arrays;

public class Ejercicio5 {
    public static void main(String[] args) {
        int[] original = {5, 8, 9, 2, 1, 6, 4, 7, 3, 10};
        int[] copia = Arrays.copyOf(original, original.length);
        System.out.print("Array original: ");
        for (int n : original) System.out.print(n + " ");
        System.out.println();
        System.out.print("Array copia: ");
        for (int n : copia) System.out.print(n + " ");
        System.out.println();
    }
}