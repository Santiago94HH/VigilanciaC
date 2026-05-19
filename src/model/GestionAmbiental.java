package model;

public class GestionAmbiental extends GestionEvento{

    public GestionAmbiental(String descripcion) {
        super (descripcion);
    }
    public void gestionar(){
        System.out.println("Notificar saneamiento básico");
    }
}
