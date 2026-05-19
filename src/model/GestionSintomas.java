package model;

public class GestionSintomas extends GestionEvento {
    public GestionSintomas(String descripcion) {
        super (descripcion);
    }
    @Override
    public void gestionar(){
        System.out.println("Activar seguimiento epidemiológico");
    }
}
