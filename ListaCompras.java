package ARRAYS;
import java.util.ArrayList;
import java.util.Scanner;

public class ListaCompras {
    public static void main(String[] args) {
        ArrayList<String> productos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("\n--- LISTA DE COMPRAS ---");
        System.out.println("1 Agregar producto");
        System.out.println("2 Eliminar producto");
        System.out.println("3 Modificar producto");
        System.out.println("4 Mostrar productos");
        System.out.println("5 Salir");
        System.out.print("Elija una opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();

        if (opcion == 1) {
            System.out.print("Nombre del producto a agregar: ");
            String nuevo = sc.nextLine();
            productos.add(nuevo);
            System.out.println("Producto agregado.");
        } else if (opcion == 2) {
            if (productos.isEmpty()) {
                System.out.println("La lista está vacía.");
            } else {
                System.out.print("Índice a eliminar (0-" + (productos.size() - 1) + "): ");
                int elim = sc.nextInt();
                if (elim >= 0 && elim < productos.size()) {
                    productos.remove(elim);
                    System.out.println("Producto eliminado.");
                } else {
                    System.out.println("Índice inválido.");
                }
            }
        } else if (opcion == 3) {
            if (productos.isEmpty()) {
                System.out.println("La lista está vacía.");
            } else {
                System.out.print("Índice a modificar (0-" + (productos.size() - 1) + "): ");
                int mod = sc.nextInt();
                sc.nextLine();
                if (mod >= 0 && mod < productos.size()) {
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();
                    productos.set(mod, nuevoNombre);
                    System.out.println("Producto modificado.");
                } else {
                    System.out.println("Índice inválido.");
                }
            }
        } else if (opcion == 4) {
            if (productos.isEmpty()) {
                System.out.println("La lista está vacía.");
            } else {
                System.out.println("Productos en la lista:");
                for (int i = 0; i < productos.size(); i++) {
                    System.out.println(i + " - " + productos.get(i));
                }
            }
        } else if (opcion == 5) {
            System.out.println("Saliendo...");
        } else {
            System.out.println("Opción no válida.");
        }
        sc.close();
    }
}
