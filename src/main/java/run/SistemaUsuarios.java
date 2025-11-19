package run;

import java.util.*;

public class SistemaUsuarios {

    private Map<Integer, Usuario> usuarios = new HashMap<>();

    // 1. Agregar usuario
    public void agregarUsuario(Usuario u) {
        usuarios.put(u.getId(), u);
    }

    // 2. Listar ordenado por nombre
    public void listarUsuarios() {
        System.out.println("\n--- Lista de usuarios (ordenados por nombre) ---");

        usuarios.values().stream()
                .sorted(Comparator.comparing(Usuario::getNombre))
                .forEach(System.out::println);
    }

    // 3. Reporte: cuántos usuarios hay por tipo
    public void reporteUsuariosPorTipo() {
        int admin = 0, editor = 0, lector = 0;

        for (Usuario u : usuarios.values()) {
            switch (u.getTipo()) {
                case "Administrador" -> admin++;
                case "Editor" -> editor++;
                case "Lector" -> lector++;
            }
        }

        System.out.println("\n--- Reporte por tipo ---");
        System.out.println("Administradores: " + admin);
        System.out.println("Editores: " + editor);
        System.out.println("Lectores: " + lector);
    }
}

