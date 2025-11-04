/*
 CC2008 – POO
 31/10/2025
 Autor: Julio César de León Molina
 Descripción: Sistema de Riego 
 Clase Main
 */
import java.util.*;

public class Main {
    private CatalogoDispositivos catalogo;
    private Scanner scanner;
    private boolean ejecutando;
    
    public Main() {
        this.catalogo = new CatalogoDispositivos();
        this.scanner = new Scanner(System.in);
        this.ejecutando = true;
    }
    
    public void iniciar() {
        cargarDatosIniciales();
        ejecutarMenuPrincipal();
    }
    
    private void cargarDatosIniciales() {
        // Carga de 10 dispositivos diversos
        catalogo.agregarDispositivo(new SensorSuelo("S001", "Sensor Norte", 0.5, 65.2));
        catalogo.agregarDispositivo(new SensorSuelo("S002", "Sensor Sur", 0.6, 72.8));
        catalogo.agregarDispositivo(new EstacionMeteorologica("E001", "Estación Central", 1.2, 25.5));
        catalogo.agregarDispositivo(new EstacionMeteorologica("E002", "Estación Este", 1.1, 28.3));
        catalogo.agregarDispositivo(new DronRiego("D001", "Dron Riego 1", 2.5));
        catalogo.agregarDispositivo(new DronRiego("D002", "Dron Riego 2", 2.8));
        catalogo.agregarDispositivo(new SensorSuelo("S003", "Sensor Este", 0.7, 58.9));
        catalogo.agregarDispositivo(new EstacionMeteorologica("E003", "Estación Oeste", 1.3, 22.1));
        catalogo.agregarDispositivo(new DronRiego("D003", "Dron Monitoreo", 3.2));
        catalogo.agregarDispositivo(new SensorSuelo("S004", "Sensor Oeste", 0.55, 68.4));
    }
    
    private void ejecutarMenuPrincipal() {
        while (ejecutando) {
            mostrarMenu();
            int opcion = leerOpcion();
            ejecutarOpcion(opcion);
        }
        scanner.close();
    }
    
    private void mostrarMenu() {
        System.out.println("\n=== SISTEMA COOPERATIVA AGRO-TECNOLÓGICA ===");
        System.out.println("1. Listar todos los equipos");
        System.out.println("2. Buscar equipo por ID");
        System.out.println("3. Buscar equipo por nombre");
        System.out.println("4. Ordenar por consumo eléctrico");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
    private int leerOpcion() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }
    
    private void ejecutarOpcion(int opcion) {
        scanner.nextLine();
        
        if (opcion == 1) {
            listarTodosEquipos();
        } else if (opcion == 2) {
            buscarPorId();
        } else if (opcion == 3) {
            buscarPorNombre();
        } else if (opcion == 4) {
            ordenarPorConsumo();
        } else if (opcion == 5) {
            salir();
        } else {
            System.out.println("Opción inválida. Intente nuevamente.");
        }
    }
    
    private void listarTodosEquipos() {
        System.out.println("\n--- LISTA COMPLETA DE EQUIPOS ---");
        List<Dispositivo> dispositivos = catalogo.listarTodos();
        if (dispositivos.isEmpty()) {
            System.out.println("No hay equipos registrados.");
        } else {
            for (int i = 0; i < dispositivos.size(); i++) {
                System.out.println((i + 1) + ". " + dispositivos.get(i));
            }
        }
    }
    
    private void buscarPorId() {
        System.out.print("Ingrese el ID a buscar: ");
        String id = scanner.nextLine();
        Dispositivo dispositivo = catalogo.buscarPorId(id);
        
        if (dispositivo != null) {
            System.out.println("\n--- EQUIPO ENCONTRADO ---");
            System.out.println(dispositivo);
        } else {
            System.out.println("No se encontró ningún equipo con ID: " + id);
        }
    }
    
    private void buscarPorNombre() {
        System.out.print("Ingrese el nombre a buscar: ");
        String nombre = scanner.nextLine();
        List<Dispositivo> resultados = catalogo.buscarPorNombre(nombre);
        
        if (!resultados.isEmpty()) {
            System.out.println("\n--- EQUIPOS ENCONTRADOS ---");
            for (int i = 0; i < resultados.size(); i++) {
                System.out.println((i + 1) + ". " + resultados.get(i));
            }
        } else {
            System.out.println("No se encontraron equipos con nombre: " + nombre);
        }
    }
    
    private void ordenarPorConsumo() {
        System.out.println("\n--- EQUIPOS ORDENADOS POR CONSUMO ELÉCTRICO ---");
        List<Dispositivo> ordenados = catalogo.ordenarPorConsumo();
        for (int i = 0; i < ordenados.size(); i++) {
            System.out.println((i + 1) + ". " + ordenados.get(i));
        }
    }
    
    private void salir() {
        ejecutando = false;
        System.out.println("¡Hasta pronto!");
    }
    
    public static void main(String[] args) {
        Main sistema = new Main();
        sistema.iniciar();
    }
}