/*
 CC2008 – POO
 22/08/2025
 Autor: Julio César de León Molina
 Descripción: Reserva de salones de evento 
 Clase Main
*/
import java.util.Scanner;

public class Main {
    //Método principal que inicia la aplicación y muestra el menú
    public static void main(String[] args) {
        Gimnasio gimnasio = new Gimnasio();
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        // Bucle principal que muestra el menú hasta que el usuario elija salir
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
        
            // Procesar la opción seleccionada por el usuario
            switch (opcion) {
                case 1:
                    agregarMiembro(gimnasio, scanner);
                    break;
                case 2:
                    agregarEntrenador(gimnasio, scanner);
                    break;
                case 3:
                    agregarRutina(gimnasio, scanner);
                    break;
                case 4:
                    asignarEntrenadorAMiembro(gimnasio, scanner);
                    break;
                case 5:
                    asignarRutinaAMiembro(gimnasio, scanner);
                    break;
                case 6:
                    mostrarRutinaMasPracticada(gimnasio);
                    break;
                case 7:
                    mostrarTotalRutinasActivas(gimnasio);
                    break;
                case 8:
                    mostrarEntrenadorMasAlumnos(gimnasio);
                    break;
                case 9:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 9);
        
        scanner.close();
    }

    //Muestra el menú de opciones disponibles en el sistema
    private static void mostrarMenu() {
        System.out.println("\n--- SISTEMA DE GESTIÓN DE GIMNASIO ---");
        System.out.println("1. Agregar miembro");
        System.out.println("2. Agregar entrenador");
        System.out.println("3. Agregar rutina");
        System.out.println("4. Asignar entrenador a miembro");
        System.out.println("5. Asignar rutina a miembro");
        System.out.println("6. Mostrar rutina más practicada");
        System.out.println("7. Mostrar total de rutinas activas");
        System.out.println("8. Mostrar entrenador con más alumnos");
        System.out.println("9. Salir");
        System.out.print("Seleccione una opción: ");
    }

    //Solicita los datos al usuario para agregar un nuevo miembro al gimnasio
    private static void agregarMiembro(Gimnasio gimnasio, Scanner scanner) {
        System.out.print("Ingrese el nombre del miembro: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el ID del miembro: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        System.out.print("Ingrese el tipo de membresía: ");
        String tipoMembresia = scanner.nextLine();
        
        Miembro miembro = new Miembro(nombre, id, tipoMembresia);
        gimnasio.agregarMiembro(miembro);
        System.out.println("Miembro agregado exitosamente.");
    }

    //Solicita los datos al usuario para agregar un nuevo entrenador al gimnasio
    private static void agregarEntrenador(Gimnasio gimnasio, Scanner scanner) {
        System.out.print("Ingrese el nombre del entrenador: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el ID del entrenador: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        System.out.print("Ingrese la especialidad del entrenador: ");
        String especialidad = scanner.nextLine();
        
        Entrenador entrenador = new Entrenador(nombre, id, especialidad);
        gimnasio.agregarEntrenador(entrenador);
        System.out.println("Entrenador agregado exitosamente.");
    }

    //Solicita los datos al usuario para agregar una nueva rutina al gimnasio
    private static void agregarRutina(Gimnasio gimnasio, Scanner scanner) {
        System.out.print("Ingrese el ID de la rutina: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        System.out.print("Ingrese la descripción de la rutina: ");
        String descripcion = scanner.nextLine();
        System.out.print("Ingrese la duración en minutos: ");
        int duracion = scanner.nextInt();
        
        Rutina rutina = new Rutina(id, descripcion, duracion);
        gimnasio.agregarRutina(rutina);
        System.out.println("Rutina agregada exitosamente.");
    }

    //Asigna un entrenador a un miembro existente
    private static void asignarEntrenadorAMiembro(Gimnasio gimnasio, Scanner scanner) {
        System.out.print("Ingrese el ID del miembro: ");
        int idMiembro = scanner.nextInt();
        System.out.print("Ingrese el ID del entrenador: ");
        int idEntrenador = scanner.nextInt();
        
        Miembro miembro = gimnasio.buscarMiembro(idMiembro);
        Entrenador entrenador = gimnasio.buscarEntrenador(idEntrenador);
        
        if (miembro != null && entrenador != null) {
            miembro.setEntrenador(entrenador);
            System.out.println("Entrenador asignado exitosamente.");
        } else {
            System.out.println("No se pudo asignar el entrenador. Verifique los IDs.");
        }
    }

    //Asigna una rutina a un miembro existente
    private static void asignarRutinaAMiembro(Gimnasio gimnasio, Scanner scanner) {
        System.out.print("Ingrese el ID del miembro: ");
        int idMiembro = scanner.nextInt();
        System.out.print("Ingrese el ID de la rutina: ");
        int idRutina = scanner.nextInt();
        
        Miembro miembro = gimnasio.buscarMiembro(idMiembro);
        Rutina rutina = gimnasio.buscarRutina(idRutina);
        
        if (miembro != null && rutina != null) {
            miembro.setRutina(rutina);
            System.out.println("Rutina asignada exitosamente.");
        } else {
            System.out.println("No se pudo asignar la rutina. Verifique los IDs.");
        }
    }

    //Muestra la rutina con mayor cantidad de practicantes
    private static void mostrarRutinaMasPracticada(Gimnasio gimnasio) {
        Rutina rutina = gimnasio.rutinaMasPracticada();
        if (rutina != null) {
            System.out.println("Rutina más practicada: " + rutina.getDescripcion());
        } else {
            System.out.println("No hay rutinas registradas.");
        }
    }

    //Muestra el total de rutinas activas en el gimnasio
    private static void mostrarTotalRutinasActivas(Gimnasio gimnasio) {
        int total = gimnasio.totalRutinasActivas();
        System.out.println("Total de rutinas activas: " + total);
    }

    //Muestra el entrenador con mayor cantidad de alumnos asignados
    private static void mostrarEntrenadorMasAlumnos(Gimnasio gimnasio) {
        Entrenador entrenador = gimnasio.entrenadorMasAlumnos();
        if (entrenador != null) {
            System.out.println("Entrenador con más alumnos: " + entrenador.getNombre());
        } else {
            System.out.println("No hay entrenadores registrados.");
        }
    }
}