//Fecha de creación: 29/8/2025
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Gimnasio gimnasio = new Gimnasio();
        GimnasioControlador controlador = new GimnasioControlador(gimnasio);
        Scanner scanner = new Scanner(System.in);
        String opcion = "";

        do {
            menuPrincipal();
            opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    registrarMiembro(controlador, scanner);
                    break;
                case "2":
                    registrarEntrenador(controlador, scanner);
                    break;
                case "3":
                    registrarRutina(controlador, scanner);
                    break;
                case "4":
                    asignarEntrenadorYRutina(controlador, scanner);
                    break;
                case "5":
                    mostrarReportes(controlador);
                    break;
                case "6":
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo, por favor");
            }
        } while (!opcion.equals("6"));

        scanner.close();
    }

    private static void menuPrincipal() {
        System.out.println("\nBienvenido al Gimnasio Pokemon!");
        System.out.println("1. Registrar Miembro");
        System.out.println("2. Registrar Entrenador");
        System.out.println("3. Registrar Rutina");
        System.out.println("4. Asignar Entrenador y Rutina a Miembro");
        System.out.println("5. Mostrar Reportes");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void registrarMiembro(GimnasioControlador controlador, Scanner scanner) {
        System.out.println("\nRegistro de miembros");
        System.out.print("Ingrese el ID del miembro: ");
        String id = scanner.nextLine();
        System.out.print("Ingrese el nombre del miembro: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el tipo de membresía: ");
        String tipoMembresia = scanner.nextLine();

        if (controlador.agregarMiembro(id, nombre, tipoMembresia)) {
            System.out.println("Miembro registrado con éxito.");
        } else {
            System.out.println("Hubo un error al registrar el miembro.");
        }
    }

    private static void registrarEntrenador(GimnasioControlador controlador, Scanner scanner) {
        System.out.println("\nRegistro de entrenador");
        System.out.print("Ingrese el ID del entrenador: ");
        String id = scanner.nextLine();
        System.out.print("Ingrese el nombre del entrenador: ");
        String nombre = scanner.nextLine();

        if (controlador.agregarEntrenador(id, nombre)) {
            System.out.println("El entrenador ha registrado con éxito.");
        } else {
            System.out.println("Hubo un error al registrar el entrenador.");
        }
    }

    private static void registrarRutina(GimnasioControlador controlador, Scanner scanner) {
        System.out.println("\nRegistro de la rutina");
        System.out.print("Ingrese el ID de la rutina: ");
        String id = scanner.nextLine();
        System.out.print("Ingrese el nombre de la rutina: ");
        String nombre = scanner.nextLine();

        if (controlador.agregarRutina(id, nombre)) {
            System.out.println("La Rutina ha sido registrada con éxito.");
        } else {
            System.out.println("Hubo un error al registrar la rutina.");
        }
    }

    private static void asignarEntrenadorYRutina(GimnasioControlador controlador, Scanner scanner) {
        System.out.println("\nAsignacioón de Entrenador y Rutina");
        System.out.print("Ingrese el ID del miembro: ");
        String miembroId = scanner.nextLine();
        System.out.print("Ingrese el ID del entrenador a asignar: ");
        String entrenadorId = scanner.nextLine();
        System.out.print("Ingrese el ID de la rutina a asignar: ");
        String rutinaId = scanner.nextLine();

        if (controlador.asignarEntrenadorYRutina(miembroId, entrenadorId, rutinaId)) {
            System.out.println("El entrenador y la rutina han sido asignados exitosamente.");
        } else {
            System.out.println("Hubo un error en la asignación. Por favor, verifique que los IDs existan.");
        }
    }

    private static void mostrarReportes(GimnasioControlador controlador) {
        System.out.println("\nReportes del Gimnasio:");
        System.out.println(controlador.getReporteRutinaPopular());
        System.out.println(controlador.getReporteRutinasActivas());
        System.out.println(controlador.getReporteEntrenadorPopular());
    }
}