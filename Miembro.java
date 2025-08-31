//Fecha de creación: 29/8/2025
public class Miembro {
    private String id;
    private String nombre;
    private String tipoMembresia;
    private Entrenador entrenadorAsignado;
    private Rutina rutinaAsignada;

    public Miembro(String id, String nombre, String tipoMembresia) {
        this.id = id;
        this.nombre = nombre;
        this.tipoMembresia = tipoMembresia;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoMembresia() {
        return tipoMembresia;
    }

    public Entrenador getEntrenadorAsignado() {
        return entrenadorAsignado;
    }

    public void setEntrenadorAsignado(Entrenador entrenadorAsignado) {
        this.entrenadorAsignado = entrenadorAsignado;
    }

    public Rutina getRutinaAsignada() {
        return rutinaAsignada;
    }

    public void setRutinaAsignada(Rutina rutinaAsignada) {
        this.rutinaAsignada = rutinaAsignada;
    }
}