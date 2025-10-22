//Ivan Andres Cruz Chamorro y Mariangel Suarez Herazo
package Cola;

import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Libreria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<String> cola = new LinkedList<>();

        while (true) {
            System.out.println("\nCOLA DE IMPRESIÓN");
            System.out.println("1. Agregar trabajo");
            System.out.println("2. Imprimir todos (de mayor a menor)");
            System.out.println("3. Ver cola");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();

            if (opcion.equals("4")) break;

            switch (opcion) {
                case "1":
                    System.out.print("Nombre del trabajo: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Tamaño (en páginas): ");
                    String tamaño = scanner.nextLine();
                    cola.add(nombre + "-" + tamaño);
                    break;

                case "2":
                    if (cola.isEmpty()) {
                        System.out.println("No hay trabajos en la cola.");
                    } else {
                        List<String> lista = new ArrayList<>(cola);
                        cola.clear();

                        // Ordenar por tamaño (mayor a menor)
                        lista.sort((a, b) -> {
                            int ta = Integer.parseInt(a.split("-")[1]);
                            int tb = Integer.parseInt(b.split("-")[1]);
                            return Integer.compare(tb, ta);
                        });

                        System.out.println("\nOrden de impresión:");
                        for (String t : lista) {
                            System.out.println("Imprimiendo: " + t);
                        }
                    }
                    break;

                case "3":
                    if (cola.isEmpty()) {
                        System.out.println("Cola vacía.");
                    } else {
                        System.out.println("\nTrabajos en cola:");
                        for (String t : cola) {
                            System.out.println(t);
                        }
                    }
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

        scanner.close();
        System.out.println("Programa finalizado.");
    }
}