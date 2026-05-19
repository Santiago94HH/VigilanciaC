package ui;

import model.CategoriaEvento;
import model.EstadoReporte;
import model.NivelRiesgo;
import model.Reporte;
import service.ReporteService;

import java.time.LocalDate;
import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner (System.in);
    private ReporteService servicio = new ReporteService();

    public void iniciar() {
        int opcion;
        boolean seguir = true;

        do {
            System.out.println("\n==Vigilancia Basada en Comunidad==");
            System.out.println("1. Comunidad (Reportar)");
            System.out.println("2. Funcionario (Gestionar)");
            System.out.println("3. Salir");
                opcion = scanner.nextInt();
                scanner.nextLine();
            switch (opcion){
                case 1:menuComunidad();
                break;

                case 2:menuFuncionario();
                break;

                case 3:seguir = false;
                break;

                default:
                    System.out.println("Opción invalida");
            }
        } while (seguir);
        System.out.println("Sistema finalizado");

    }

    private void menuComunidad(){
        int opcion;

        do {
            System.out.println("\n==Modo Comunidad==");
            System.out.println("1.Registrar reporte");
            System.out.println("2.Volver");
                opcion = scanner.nextInt();
                scanner.nextLine();
            switch (opcion){
                case 1:registrar();
                break;
            }
        } while (opcion != 2);
    }

    private void menuFuncionario(){
        int opcion;

        do{
            System.out.println("\n==Modo Funcionario==");
            System.out.println("1. Ver reportes");
            System.out.println("2. Buscar por sector");
            System.out.println("3. Clasificar riesgo");
            System.out.println("4. Actualizar estado");
            System.out.println("5. Gestionar reporte");
            System.out.println("6. Volver");
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion){
                case 1:servicio.mostrarReporte();
                break;
                case 2:buscar();
                break;
                case 3:clasificarRiesgo();
                break;
                case 4:actualizarEstado();
                break;
                case 5:servicio.gestionarReporte();
                break;
            }
        } while (opcion != 6);
    }

    private void registrar(){
        System.out.println("Tipo de documento:");
        String tipoDoc = scanner.nextLine();

        System.out.println("Número de documento:");
        String numDoc = scanner.nextLine();

        System.out.println("Nombre:");
        String nombre = scanner.nextLine();

        System.out.println("Sector:");
        String sector = scanner.nextLine();

        System.out.println("Seleccione una categoría:");
        System.out.println("1. Síntomas en personas");
        System.out.println("2. Problemas con animales");
        System.out.println("3. Problemas ambientales");
        System.out.println("4. Muerte en comunidad");
        System.out.println("5. Varios casos similares");

        int opcionCategoria = scanner.nextInt();
        scanner.nextLine();

        CategoriaEvento categoria = null;

        switch (opcionCategoria){
            case 1: categoria = CategoriaEvento.Sintomas_en_personas; break;
            case 2: categoria = CategoriaEvento.Problemas_con_animales; break;
            case 3: categoria = CategoriaEvento.Problemas_ambientales; break;
            case 4: categoria = CategoriaEvento.Muerte_en_comunidad; break;
            case 5: categoria = CategoriaEvento.Varios_casos_similares; break;
        }

        System.out.println("Descripción:");
        String descripcion = scanner.nextLine();

        NivelRiesgo nivel = NivelRiesgo.Pendiente;

        LocalDate fecha = LocalDate.now();
        EstadoReporte estado = EstadoReporte.Pendiente;

        Reporte reporte = new Reporte(tipoDoc, numDoc, sector, categoria, descripcion,nivel,
                                fecha, estado);

        servicio.registrarReporte(reporte);
        System.out.println("Reporte registrado correctamente");
    }

    private void buscar(){
        System.out.println("Ingrese el sector");
        String sector = scanner.nextLine();
        servicio.buscarPorSector(sector);
    }

    private void clasificarRiesgo(){
        System.out.println("Ingrese el numero de documento");
        String numDocumento = scanner.nextLine();

        System.out.println("Seleccione el nivel de riesgo:");
        System.out.println("1. Bajo");
        System.out.println("2. Medio");
        System.out.println("3. Alto");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        NivelRiesgo nivelRiesgo = null;
        switch (opcion){
            case 1: nivelRiesgo = NivelRiesgo.Bajo; break;
            case 2: nivelRiesgo = NivelRiesgo.Medio; break;
            case 3: nivelRiesgo = NivelRiesgo.Alto; break;
        }
        servicio.clasificarRiesgo(numDocumento, nivelRiesgo);
    }

    private void actualizarEstado(){
        System.out.println("Ingrese el numero de documento");
        String numDocumento = scanner.nextLine();

        System.out.println("Ingrese el nuevo estado");
        System.out.println("Seleccione el nuevo estado");;
        System.out.println("1. Pendiente");
        System.out.println("2. En proceso");
        System.out.println("3. Resuelto");

        int opcionEstado = scanner.nextInt();
        scanner.nextLine();

        EstadoReporte estado = null;

        switch (opcionEstado){
            case 1: estado = EstadoReporte.Pendiente; break;
            case 2: estado = EstadoReporte.En_Proceso; break;
            case 3: estado = EstadoReporte.Atendido; break;
        }
        servicio.actualizarEstadoReporte(numDocumento, estado);
    }


}
