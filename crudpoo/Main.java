package crudpoo;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorArticulos gestor = new GestorArticulos();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        
        System.out.println("SISTEMA DE GESTIÓN DE ARTÍCULOS INICIADO");
        
        do {
            try {
                mostrarMenu();
                opcion = leerOpcionMenu(scanner);
                
                switch (opcion) {
                    case 1:
                        gestor.crear();
                        break;
                    case 2:
                        gestor.listar();
                        break;
                    case 3:
                        gestor.modificar();
                        break;
                    case 4:
                        gestor.eliminar();
                        break;
                    case 5:
                        System.out.println("¡Hasta luego! Gracias por usar el sistema.");
                        break;
                    default:
                        System.out.println("Opción inválida. Por favor, seleccione 1-5.");
                }
                
                if (opcion != 5) {
                    pausa(scanner);
                }
                
            } catch (Exception e) {
                System.out.println("Error crítico inesperado: " + e.getMessage());
                System.out.println("Reiniciando menú...");
                pausa(scanner);
            }
            
        } while (opcion != 5);
        
        // Cerrar recursos
        gestor.cerrarRecursos();
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("GESTIÓN DE ARTÍCULOS - MENÚ PRINCIPAL");
        System.out.println("=".repeat(50));
        System.out.println("1. Crear artículo");
        System.out.println("2. Listar artículos");
        System.out.println("3. Modificar artículo");
        System.out.println("4. Eliminar artículo");
        System.out.println("5. Salir");
        System.out.println("-".repeat(50));
        System.out.print("Seleccione una opción (1-5): ");
    }
    
    private static int leerOpcionMenu(Scanner scanner) {
        while (true) {
            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); 
                return opcion;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Por favor, ingrese un número (1-5): ");
                scanner.nextLine(); 
            }
        }
    }
    
    private static void pausa(Scanner scanner) {
        System.out.println("\n Presione Enter para continuar...");
        scanner.nextLine();
    }
}