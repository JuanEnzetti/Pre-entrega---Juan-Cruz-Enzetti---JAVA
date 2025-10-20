package crudpoo;
public abstract class EntidadBase {
    protected int id;
    
    public abstract void mostrarInformacion();
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
}