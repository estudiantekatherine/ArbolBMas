import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("║   Árbol B+ – Configuración   ║");
        System.out.print("  Ingrese el orden del árbol (mínimo 3): ");
        int orden = leerEntero(sc);
        while (orden < 3) {
            System.out.print("  El orden debe ser al menos 3. Intente de nuevo: ");
            orden = leerEntero(sc);
        }

        ArbolBMas arbol = new ArbolBMas(orden);
        System.out.println("  Árbol B+ de orden " + orden + " creado.\n");

        int opcion;
        do {
            mostrarMenu();
            System.out.print("  Seleccione una opción: ");
            opcion = leerEntero(sc);
            sc.nextLine(); // Limpiar buffer.

            switch (opcion) {
                case 1 -> {
                    //Insertar
                    System.out.print("  Ingrese la llave (número entero): ");
                    int llave = leerEntero(sc);
                    sc.nextLine();
                    System.out.print("  Ingrese el valor (texto): ");
                    String valor = sc.nextLine().trim();
                    arbol.insertar(llave, valor);
                    System.out.println("  ✔  Elemento (" + llave + ", \"" + valor + "\") insertado.");
                }
                case 2 -> {
                    //Buscar
                    System.out.print("  Ingrese la llave a buscar: ");
                    int bLlave = leerEntero(sc);
                    String resultado = arbol.buscar(bLlave);
                    if (resultado != null)
                        System.out.println("  ✔  Encontrado → \"" + resultado + "\"");
                    else
                        System.out.println("  ✘  La llave " + bLlave + " no existe en el árbol.");
                }
                case 3 -> {
                    //Eliminar
                    System.out.print("  Ingrese la llave a eliminar: ");
                    int eLlave = leerEntero(sc);
                    boolean ok = arbol.eliminar(eLlave);
                    System.out.println(ok
                            ? "  ✔  Llave " + eLlave + " eliminada."
                            : "  ✘  La llave " + eLlave + " no existe en el árbol.");
                }
                case 4 -> {
                    //Recorrer
                    System.out.print("  Ingrese la llave de inicio: ");
                    int rLlave = leerEntero(sc);
                    System.out.print("  ¿Cuántos elementos desea ver (n)? ");
                    int n = leerEntero(sc);
                    arbol.recorrer(rLlave, n);
                }
                case 5 -> {
                    //Imprimir árbol
                    System.out.println("  Estructura actual del árbol:");
                    arbol.imprimirArbol();
                }
                case 0 ->
                        System.out.println("\n  ¡Hasta luego!\n");
                default ->
                        System.out.println("  Opción no válida. Intente de nuevo.");
            }

        } while (opcion != 0);

        sc.close();
    }


    // Muestra el menú principal.
    private static void mostrarMenu() {
        System.out.println("║         Árbol B+ – Menú      ║");
        System.out.println("║  1. Insertar elemento        ║");
        System.out.println("║  2. Buscar elemento          ║");
        System.out.println("║  3. Eliminar elemento        ║");
        System.out.println("║  4. Recorrer desde una llave ║");
        System.out.println("║  5. Imprimir árbol           ║");
        System.out.println("║  0. Salir                    ║");
    }


    // Lee un entero con manejo de errores para que el programa no crashee.
    private static int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("  Entrada inválida, ingrese un número entero: ");
            sc.next();
        }
        return sc.nextInt();
    }
}