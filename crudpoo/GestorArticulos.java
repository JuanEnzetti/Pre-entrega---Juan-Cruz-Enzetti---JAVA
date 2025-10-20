package crudpoo;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class GestorArticulos implements OperacionesCRUD {
    private ArrayList<Articulo> articulos;
    private Scanner scanner;
    private int contadorId;
    
    public GestorArticulos() {
        this.articulos = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.contadorId = 1;
    }
    
    @Override
    public void crear() {
        try {
            System.out.println("\n--- CREAR NUEVO ARTÍCULO ---");
            System.out.print("Ingrese descripción: ");
            String descripcion = scanner.nextLine().trim();
            
            if (descripcion.isEmpty()) {
                System.out.println("Error: La descripción no puede estar vacía.");
                return;
            }
            
            System.out.print("Ingrese precio: ");
            double precio = leerDoublePositivo("precio");
            
            Articulo nuevoArticulo = new Articulo(contadorId++, descripcion, precio);
            articulos.add(nuevoArticulo);
            
            System.out.println("Artículo creado exitosamente!");
            
        } catch (Exception e) {
            System.out.println("Error inesperado al crear artículo: " + e.getMessage());
        }
    }
    
    @Override
    public void listar() {
        System.out.println("\n--- LISTA DE ARTÍCULOS ---");
        if (articulos.isEmpty()) {
            System.out.println("No hay artículos registrados.");
        } else {
            for (Articulo articulo : articulos) {
                articulo.mostrarInformacion();
            }
            System.out.println("Total: " + articulos.size() + " artículo(s)");
        }
    }
    
    @Override
    public void modificar() {
        try {
            System.out.println("\n--- MODIFICAR ARTÍCULO ---");
            listar();
            
            if (articulos.isEmpty()) {
                return;
            }
            
            System.out.print("Ingrese ID del artículo a modificar: ");
            int id = leerEnteroPositivo("ID");
            
            Articulo articulo = buscarPorId(id);
            if (articulo != null) {
                System.out.println("Artículo actual:");
                articulo.mostrarInformacion();
                
                System.out.print("Nueva descripción (actual: '" + articulo.getDescripcion() + "'): ");
                String nuevaDesc = scanner.nextLine().trim();
                if (!nuevaDesc.isEmpty()) {
                    articulo.setDescripcion(nuevaDesc);
                }
                
                System.out.print("Nuevo precio (actual: $" + articulo.getPrecio() + "): ");
                String nuevoPrecioStr = scanner.nextLine().trim();
                if (!nuevoPrecioStr.isEmpty()) {
                    try {
                        double nuevoPrecio = Double.parseDouble(nuevoPrecioStr);
                        if (nuevoPrecio >= 0) {
                            articulo.setPrecio(nuevoPrecio);
                        } else {
                            System.out.println("El precio no puede ser negativo. Se mantiene el precio actual.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Formato de precio inválido. Se mantiene el precio actual.");
                    }
                }
                
                System.out.println("Artículo modificado exitosamente!");
            } else {
                System.out.println("Artículo con ID " + id + " no encontrado.");
            }
            
        } catch (Exception e) {
            System.out.println("Error inesperado al modificar artículo: " + e.getMessage());
        }
    }
    
    @Override
    public void eliminar() {
        try {
            System.out.println("\n--- ELIMINAR ARTÍCULO ---");
            listar();
            
            if (articulos.isEmpty()) {
                return;
            }
            
            System.out.print("Ingrese ID del artículo a eliminar: ");
            int id = leerEnteroPositivo("ID");
            
            Articulo articulo = buscarPorId(id);
            if (articulo != null) {
                System.out.println("Artículo a eliminar:");
                articulo.mostrarInformacion();
                
                System.out.print("¿Está seguro de que desea eliminar este artículo? (s/n): ");
                String confirmacion = scanner.nextLine().trim().toLowerCase();
                
                if (confirmacion.equals("s") || confirmacion.equals("si")) {
                    articulos.remove(articulo);
                    System.out.println("Artículo eliminado exitosamente!");
                } else {
                    System.out.println("Eliminación cancelada.");
                }
            } else {
                System.out.println("Artículo con ID " + id + " no encontrado.");
            }
            
        } catch (Exception e) {
            System.out.println("Error inesperado al eliminar artículo: " + e.getMessage());
        }
    }
    private Articulo buscarPorId(int id) {
        for (Articulo articulo : articulos) {
            if (articulo.getId() == id) {
                return articulo;
            }
        }
        return null;
    }
    
    private double leerDoublePositivo(String campo) {
        while (true) {
            try {
                double valor = scanner.nextDouble();
                scanner.nextLine(); 
                
                if (valor >= 0) {
                    return valor;
                } else {
                    System.out.print("El " + campo + " no puede ser negativo. Intente nuevamente: ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Ingrese un número válido para " + campo + ": ");
                scanner.nextLine(); 
            }
        }
    }
    
    private int leerEnteroPositivo(String campo) {
        while (true) {
            try {
                int valor = scanner.nextInt();
                scanner.nextLine();
                
                if (valor > 0) {
                    return valor;
                } else {
                    System.out.print("El " + campo + " debe ser positivo. Intente nuevamente: ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Ingrese un número entero válido para " + campo + ": ");
                scanner.nextLine(); 
            }
        }
    }
    
    // Método para cerrar recursos
    public void cerrarRecursos() {
        if (scanner != null) {
            scanner.close();
        }
    }
}