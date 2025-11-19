package run;

public class Administrador extends Usuario {
    private int nivelDeAcceso;

    public Administrador(int id, String nombre, String email, int nivelDeAcceso) {
        super(id, nombre, email);
        this.nivelDeAcceso = nivelDeAcceso;
    }

    public int getNivelDeAcceso() {
        return nivelDeAcceso;
    }

    @Override
    public String getTipo() {
        return "Administrador";
    }
}

