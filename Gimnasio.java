//Fecha de creación: 29/8/2025
import java.util.ArrayList;

public class Gimnasio {
    private ArrayList<Miembro> miembros;
    private ArrayList<Entrenador> entrenadores;
    private ArrayList<Rutina> rutinas;

    public Gimnasio() {
        this.miembros = new ArrayList<>();
        this.entrenadores = new ArrayList<>();
        this.rutinas = new ArrayList<>();
    }

    public void agregarMiembro(Miembro miembro) {
        miembros.add(miembro);
    }

    public void agregarEntrenador(Entrenador entrenador) {
        entrenadores.add(entrenador);
    }

    public void agregarRutina(Rutina rutina) {
        rutinas.add(rutina);
    }

    public Miembro buscarMiembroPorId(String id) {
        for (Miembro m : miembros) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    public Entrenador buscarEntrenadorPorId(String id) {
        for (Entrenador e : entrenadores) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }

    public Rutina buscarRutinaPorId(String id) {
        for (Rutina r : rutinas) {
            if (r.getId().equals(id)) {
                return r;
            }
        }
        return null;
    }

    public Rutina getRutinaPopular() {
        if (rutinas.isEmpty()) return null;
        Rutina rutinaMasPopular = null;
        int maxPracticantes = 0;
        for (Rutina r : rutinas) {
            int practicantes = 0;
            for (Miembro m : miembros) {
                if (m.getRutinaAsignada() != null && m.getRutinaAsignada().getId().equals(r.getId())) {
                    practicantes++;
                }
            }
            if (practicantes > maxPracticantes) {
                maxPracticantes = practicantes;
                rutinaMasPopular = r;
            }
        }
        return rutinaMasPopular;
    }

    public int getRutinasActivas() {
        int count = 0;
        for (Rutina r : rutinas) {
            if (r.isActiva()) {
                count++;
            }
        }
        return count;
    }

    public Entrenador getEntrenadorPopular() {
        if (entrenadores.isEmpty()) return null;
        Entrenador entrenadorMasDemandado = null;
        int maxAlumnos = 0;
        for (Entrenador e : entrenadores) {
            int alumnosCount = 0;
            for (Miembro m : miembros) {
                if (m.getEntrenadorAsignado() != null && m.getEntrenadorAsignado().getId().equals(e.getId())) {
                    alumnosCount++;
                }
            }
            if (alumnosCount > maxAlumnos) {
                maxAlumnos = alumnosCount;
                entrenadorMasDemandado = e;
            }
        }
        return entrenadorMasDemandado;
    }
}