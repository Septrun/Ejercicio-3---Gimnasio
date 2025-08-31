//Fecha de creación: 29/8/2025
import java.util.ArrayList;

public class Entrenador {
    private String id;
    private String nombre;
    private ArrayList<Miembro> miembrosACargo;

    public Entrenador(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.miembrosACargo = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Miembro> getMiembrosACargo() {
        return miembrosACargo;
    }

    public void agregarMiembro(Miembro miembro) {
        this.miembrosACargo.add(miembro);
    }
}