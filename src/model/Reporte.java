package model;

import java.time.LocalDate;
public class Reporte {
    private String tipoDocumento;
    private String numDocumento;
    private String nombre;
    private String sector;
    private CategoriaEvento categoria;
    private String descripcion;
    private NivelRiesgo nivelRiesgo;
    private LocalDate fecha;
    private EstadoReporte estado;

    public Reporte (String tipoDocumento, String numDocumento, String sector,
                    CategoriaEvento categoria, String descripcion, NivelRiesgo nivelRiesgo, LocalDate fecha, EstadoReporte estado) {
        this.tipoDocumento=tipoDocumento;
        this.numDocumento=numDocumento;
        this.sector=sector;
        this.categoria=categoria;
        this.descripcion=descripcion;
        this.nivelRiesgo=nivelRiesgo;
        this.fecha=fecha;
        this.estado=estado;
    }
    public String getSector(){
        return sector;
    }
    public String getNumDocumento(){
        return numDocumento;
    }
    public NivelRiesgo getNivelRiesgo(){
        return nivelRiesgo;
    }

    public void setNivelRiesgo(NivelRiesgo nivelRiesgo) {
        this.nivelRiesgo = nivelRiesgo;
    }

    public void mostrarReporte(){

        System.out.println("\n--------------------");
        System.out.println("Reporte");
        System.out.println("--------------------");

        System.out.println("Tipo de documento: "+ tipoDocumento);
        System.out.println("Numero de documento: " + numDocumento);
        System.out.println("Sector: " + sector);
        System.out.println("Categoria: " + categoria);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Nivel de riesgo: " + nivelRiesgo);
        System.out.println("Fecha: " + fecha);
        System.out.println("Estado: " + estado);

        System.out.println("---------------------\n");
    }

    public GestionEvento crearGestion(){
        switch (categoria){
            case Sintomas_en_personas:
                return new GestionSintomas(descripcion);
            case Problemas_ambientales:
                return new GestionAmbiental(descripcion);
            default:
                return null;
        }
    }

    public void actualizarEstado(EstadoReporte nuevoEstado){
        this.estado = nuevoEstado;
    }
}
