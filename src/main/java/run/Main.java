import run.Administrador;
import run.Editor;
import run.Lector;
import run.SistemaUsuarios;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaUsuarios sistema = new SistemaUsuarios();

        System.out.println("=== Registro de Usuarios ===");

        boolean continuar = true;

        while (continuar) {

            System.out.println("\nSeleccione el tipo de usuario a registrar:");
            System.out.println("1. Administrador");
            System.out.println("2. Editor");
            System.out.println("3. Lector");
            System.out.println("4. Salir");

            int opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            if (opcion == 4) break;

            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            switch (opcion) {

                case 1 -> {
                    System.out.print("Nivel de acceso (int): ");
                    int nivel = sc.nextInt();
                    sistema.agregarUsuario(new Administrador(id, nombre, email, nivel));
                }

                case 2 -> {
                    System.out.print("Ingrese secciones separadas por coma: ");
                    String entrada = sc.nextLine();
                    List<String> secciones = Arrays.asList(entrada.split(","));
                    sistema.agregarUsuario(new Editor(id, nombre, email, secciones));
                }

                case 3 -> {
                    System.out.print("Ingrese temas favoritos separados por coma: ");
                    String entrada = sc.nextLine();
                    Set<String> temas = new HashSet<>(Arrays.asList(entrada.split(",")));
                    sistema.agregarUsuario(new Lector(id, nombre, email, temas));
                }

                default -> System.out.println("Opción no válida.");
            }
        }

        // Mostrar todos los usuarios
        sistema.listarUsuarios();

        // Mostrar reporte final
        sistema.reporteUsuariosPorTipo();

        sc.close();
    }
}
