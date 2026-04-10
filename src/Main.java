import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SistemaAduanas sistema = new SistemaAduanas();
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            System.out.print("Seleccione una opcion: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    registrarPaquete(scanner, sistema);
                    break;
                case "2":
                    sistema.buscarEnHistorico(leerEntero(scanner, "Ingrese el ID a buscar en el historico: "));
                    break;
                case "3":
                    sistema.buscarUrgente(leerEntero(scanner, "Ingrese el ID urgente a buscar: "));
                    break;
                case "4":
                    int minId = leerEntero(scanner, "ID minimo: ");
                    int maxId = leerEntero(scanner, "ID maximo: ");
                    sistema.buscarPorRango(minId, maxId);
                    break;
                case "5":
                    sistema.listarTodos();
                    break;
                case "6":
                    sistema.despacharPaquete(leerEntero(scanner, "Ingrese el ID a despachar: "));
                    break;
                case "7":
                    int idActualizar = leerEntero(scanner, "Ingrese el ID a actualizar: ");
                    System.out.print("Nuevo destino: ");
                    String nuevoDestino = scanner.nextLine();
                    sistema.actualizarDestino(idActualizar, nuevoDestino);
                    break;
                case "8":
                    sistema.eliminarUrgente(leerEntero(scanner, "Ingrese el ID urgente a eliminar: "));
                    break;
                case "9":
                    sistema.cargarArchivo("datos_aleatorios.txt");
                    break;
                case "10":
                    sistema.cargarArchivo("datos_ordenados.txt");
                    break;
                case "0":
                    continuar = false;
                    System.out.println("Saliendo del sistema.");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("=== Sistema de Gestion de Aduanas ===");
        System.out.println("1. Registrar un nuevo paquete");
        System.out.println("2. Buscar un paquete en el historico");
        System.out.println("3. Buscar un paquete urgente");
        System.out.println("4. Buscar listado de paquetes por rango");
        System.out.println("5. Listar todos los paquetes");
        System.out.println("6. Despachar un paquete");
        System.out.println("7. Actualizar destino de un paquete");
        System.out.println("8. Eliminar un paquete del listado de urgentes");
        System.out.println("9. Cargar datos_aleatorios.txt");
        System.out.println("10. Cargar datos_ordenados.txt");
        System.out.println("0. Salir");
    }

    private static void registrarPaquete(Scanner scanner, SistemaAduanas sistema) {
        int id = leerEntero(scanner, "ID: ");
        System.out.print("Destino: ");
        String destino = scanner.nextLine();
        double costo = leerDouble(scanner, "Costo de envio: ");
        boolean urgente = leerBoolean(scanner, "Es urgente? (true/false): ");
        sistema.registrarPaquete(id, destino, costo, urgente);
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static double leerDouble(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine();
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero decimal valido.");
            }
        }
    }

    private static boolean leerBoolean(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim().toLowerCase();
            if ("true".equals(entrada)) {
                return true;
            }
            if ("false".equals(entrada)) {
                return false;
            }
            System.out.println("Ingrese solo true o false.");
        }
    }
}
