package ARRAYS;
import java.util.ArrayList;
import java.util.Scanner;

public class AgendaTelefonica {
    public static void main(String[] args) {
        ArrayList<String> contactos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("\n--- AGENDA TELEFÓNICA ---");
            System.out.println("1 Agregar contacto");
            System.out.println("2 Mostrar contactos");
            System.out.println("3 Buscar contacto");
            System.out.println("4 Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.print("Nombre del contacto: ");
                String nombre = sc.nextLine();
                contactos.add(nombre);
                System.out.println("Contacto agregado.");
            } else if (opcion == 2) {
                if (contactos.isEmpty()) {
                    System.out.println("La agenda está vacía.");
                } else {
                    System.out.println("Lista de contactos:");
                    for (int i = 0; i < contactos.size(); i++) {
                        System.out.println((i + 1) + ". " + contactos.get(i));
                    }
                }
            } else if (opcion == 3) {
                System.out.print("Nombre a buscar: ");
                String buscar = sc.nextLine();
                if (contactos.contains(buscar)) {
                    System.out.println("El contacto \"" + buscar + "\" existe en la agenda.");
                } else {
                    System.out.println("El contacto \"" + buscar + "\" no existe.");
                }
            } else if (opcion == 4) {
                System.out.println("Saliendo de la agenda...");
            } else {
                System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
        sc.close();
    }
}