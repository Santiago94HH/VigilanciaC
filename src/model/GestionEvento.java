package model;

public abstract class GestionEvento {

    protected String descripcion;

    public GestionEvento(String descripcion) {
        this.descripcion = descripcion;
    }
    public abstract void gestionar();
}
