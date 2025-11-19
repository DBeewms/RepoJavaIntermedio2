package run;

import java.util.Set;

public class Lector extends Usuario {
    private Set<String> temasFavoritos;

    public Lector(int id, String nombre, String email, Set<String> temasFavoritos) {
        super(id, nombre, email);
        this.temasFavoritos = temasFavoritos;
    }

    public Set<String> getTemasFavoritos() {
        return temasFavoritos;
    }

    @Override
    public String getTipo() {
        return "Lector";
    }
}

