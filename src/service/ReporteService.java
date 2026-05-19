package service;

import model.EstadoReporte;
import model.GestionEvento;
import model.NivelRiesgo;
import model.Reporte;

import java.util.ArrayList;

    public class ReporteService {

        private ArrayList<Reporte> reportes = new ArrayList<>();

        public void registrarReporte(Reporte reporte) {
            reportes.add(reporte);
        }

        public void mostrarReporte() {
            if (reportes.isEmpty()) {
                System.out.println("No hay reportes registrados");
                return;
            }
            for (Reporte r : reportes) {
                r.mostrarReporte();
            }
        }
        public void buscarPorSector (String sector){
            boolean encontrado = false;
            for (Reporte r : reportes){
                if(r.getSector().equalsIgnoreCase(sector)){
                    r.mostrarReporte();
                    encontrado = true;
                }
            }
            if(!encontrado){
                System.out.println("No se encontraron reportes en ese sector");
            }
        }

        public void clasificarRiesgo (String numDocumento, NivelRiesgo nivelRiesgo){
            for (Reporte r : reportes) {
                if (r.getNumDocumento().equals(numDocumento)){
                    r.setNivelRiesgo(nivelRiesgo);
                    System.out.println("Riesgo clasificado correctamente");
                    return;
                }
            }
            System.out.println("Reporte no encontrado");
        }

        public void actualizarEstadoReporte(String numDocumento, EstadoReporte nuevoEstado){
            for (Reporte r : reportes){
                if (r.getNumDocumento().equals(numDocumento)){
                    r.actualizarEstado(nuevoEstado);
                    System.out.println("Estado actualizado correctamente");
                    return;
                }
            }
            System.out.println("Reporte no encontrado");
        }
        public void gestionarReporte(){
            for (Reporte r : reportes){
                System.out.println("\nGestionando reporte:");
                r.mostrarReporte();

                GestionEvento gestion = r.crearGestion();

                if(gestion !=null){
                    gestion.gestionar();
                }else{
                    System.out.println("No hay gestión definida para esta categoría");
                }
            }
        }
    }

