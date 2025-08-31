//Fecha de creación: 29/8/2025
public class Rutina {
    private String id;
    private String nombre;
    private boolean activa;

    public Rutina(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.activa = true;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}