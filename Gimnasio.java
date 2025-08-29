/*
 CC2008 – POO
 22/08/2025
 Autor: Julio César de León Molina
 Descripción: Reserva de salones de evento 
 Clase Gimnasio
*/
import java.util.ArrayList;

public class Gimnasio {
    private ArrayList<Miembro> miembros;
    private ArrayList<Entrenador> entrenadores;
    private ArrayList<Rutina> rutinas;

    //Inicializa las listas vacías para miembros, entrenadores y rutinas
    public Gimnasio() {
        this.miembros = new ArrayList<>();
        this.entrenadores = new ArrayList<>();
        this.rutinas = new ArrayList<>();
    }

    //Agrega un nuevo miembro a la lista de miembros
    public void agregarMiembro(Miembro miembro) {
        miembros.add(miembro);
    }

    //Elimina un miembro de la lista basado en su ID
    public void eliminarMiembro(int id) {
        for (int i = 0; i < miembros.size(); i++) {
            if (miembros.get(i).getId() == id) {
                miembros.remove(i);
                return;
            }
        }
    }

    //Busca un miembro en la lista basado en su ID
    public Miembro buscarMiembro(int id) {
        for (Miembro miembro : miembros) {
            if (miembro.getId() == id) {
                return miembro;
            }
        }
        return null;
    }

    //Agrega un nuevo entrenador a la lista de entrenadores del gimnasio
    public void agregarEntrenador(Entrenador entrenador) {
        entrenadores.add(entrenador);
    }

    //Elimina un entrenador de la lista basado en su ID
    public void eliminarEntrenador(int id) {
        for (int i = 0; i < entrenadores.size(); i++) {
            if (entrenadores.get(i).getId() == id) {
                entrenadores.remove(i);
                return;
            }
        }
    }

    //Busca un entrenador en la lista basado en su ID
    public Entrenador buscarEntrenador(int id) {
        for (Entrenador entrenador : entrenadores) {
            if (entrenador.getId() == id) {
                return entrenador;
            }
        }
        return null;
    }

    //Agrega una nueva rutina a la lista de rutinas del gimnasio
    public void agregarRutina(Rutina rutina) {
        rutinas.add(rutina);
    }

    //Elimina una rutina de la lista basado en su ID
    public void eliminarRutina(int id) {
        for (int i = 0; i < rutinas.size(); i++) {
            if (rutinas.get(i).getId() == id) {
                rutinas.remove(i);
                return;
            }
        }
    }

    //Busca una rutina en la lista basado en su ID
    public Rutina buscarRutina(int id) {
        for (Rutina rutina : rutinas) {
            if (rutina.getId() == id) {
                return rutina;
            }
        }
        return null;
    }

    //Encuentra la rutina con mayor cantidad de practicantes
    public Rutina rutinaMasPracticada() {
        if (rutinas.isEmpty()) return null;
        
        Rutina masPracticada = rutinas.get(0);
        int maxCount = contarMiembrosConRutina(masPracticada.getId());
        
        for (Rutina rutina : rutinas) {
            int count = contarMiembrosConRutina(rutina.getId());
            if (count > maxCount) {
                maxCount = count;
                masPracticada = rutina;
            }
        }
        
        return masPracticada;
    }

    //Recuento de miembros según una rutina específica
    private int contarMiembrosConRutina(int rutinaId) {
        int count = 0;
        for (Miembro miembro : miembros) {
            if (miembro.getRutina() != null && miembro.getRutina().getId() == rutinaId) {
                count++;
            }
        }
        return count;
    }

    //Calcula el total de rutinas que están marcadas como activas
    public int totalRutinasActivas() {
        int count = 0;
        for (Rutina rutina : rutinas) {
            if (rutina.isActiva()) {
                count++;
            }
        }
        return count;
    }

    //Encuentra el entrenador con mayor cantidad de alumnos asignados
    public Entrenador entrenadorMasAlumnos() {
        if (entrenadores.isEmpty()) return null;
        
        Entrenador masOcupado = entrenadores.get(0);
        int maxAlumnos = contarAlumnosDeEntrenador(masOcupado.getId());
        
        for (Entrenador entrenador : entrenadores) {
            int alumnos = contarAlumnosDeEntrenador(entrenador.getId());
            if (alumnos > maxAlumnos) {
                maxAlumnos = alumnos;
                masOcupado = entrenador;
            }
        }
        
        return masOcupado;
    }

    //Recuento alumnos asignados a un entrenador
    private int contarAlumnosDeEntrenador(int entrenadorId) {
        int count = 0;
        for (Miembro miembro : miembros) {
            if (miembro.getEntrenador() != null && miembro.getEntrenador().getId() == entrenadorId) {
                count++;
            }
        }
        return count;
    }
}