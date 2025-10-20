package crudpoo;
public class Articulo extends EntidadBase {
    private String descripcion;
    private double precio;
    

    public Articulo(int id, String descripcion, double precio) {
        this.id = id;
        this.descripcion = descripcion;
        this.precio = precio;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("ID: " + id + 
                         " | Descripción: " + descripcion + 
                         " | Precio: $" + precio);
    }
    
    @Override
    public String toString() {
        return "Articulo{id=" + id + ", descripcion='" + descripcion + "', precio=" + precio + "}";
    }
}