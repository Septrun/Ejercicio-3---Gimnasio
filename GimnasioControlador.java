//Fecha de creación: 29/8/2025
public class GimnasioControlador {
    private Gimnasio modelo;

    public GimnasioControlador(Gimnasio modelo) {
        this.modelo = modelo;
    }

    public boolean agregarMiembro(String id, String nombre, String tipoMembresia) {
        Miembro nuevoMiembro = new Miembro(id, nombre, tipoMembresia);
        modelo.agregarMiembro(nuevoMiembro);
        return true;
    }

    public boolean agregarEntrenador(String id, String nombre) {
        Entrenador nuevoEntrenador = new Entrenador(id, nombre);
        modelo.agregarEntrenador(nuevoEntrenador);
        return true;
    }

    public boolean agregarRutina(String id, String nombre) {
        Rutina nuevaRutina = new Rutina(id, nombre);
        modelo.agregarRutina(nuevaRutina);
        return true;
    }

    public boolean asignarEntrenadorYRutina(String miembroId, String entrenadorId, String rutinaId) {
        Miembro miembro = modelo.buscarMiembroPorId(miembroId);
        Entrenador entrenador = modelo.buscarEntrenadorPorId(entrenadorId);
        Rutina rutina = modelo.buscarRutinaPorId(rutinaId);

        if (miembro != null && entrenador != null && rutina != null) {
            miembro.setEntrenadorAsignado(entrenador);
            miembro.setRutinaAsignada(rutina);
            entrenador.agregarMiembro(miembro);
            return true;
        }
        return false;
    }

    public String getReporteRutinaPopular() {
        Rutina rutina = modelo.getRutinaPopular();
        if (rutina != null) {
            return "La rutina más popular es: " + rutina.getNombre() + " (ID: " + rutina.getId() + ")";
        }
        return "No hay rutinas asignadas a miembros.";
    }

    public String getReporteRutinasActivas() {
        int count = modelo.getRutinasActivas();
        return "El número total de rutinas activas es de: " + count;
    }

    public String getReporteEntrenadorPopular() {
        Entrenador entrenador = modelo.getEntrenadorPopular();
        if (entrenador != null) {
            return "El entrenador más popular es: " + entrenador.getNombre() + " (ID: " + entrenador.getId() + ")";
        }
        return "No hay entrenadores con alumnos a cargo.";
    }
}