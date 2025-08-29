/*
 CC2008 – POO
 22/08/2025
 Autor: Julio César de León Molina
 Descripción: Reserva de salones de evento 
 Clase Miembro
*/
public class Miembro {
    private String nombre;
    private int id;
    private String tipoMembresia;
    private Entrenador entrenador;
    private Rutina rutina;

    //Crear un nuevo miembro del gimnasio
    public Miembro(String nombre, int id, String tipoMembresia) {
        this.nombre = nombre;
        this.id = id;
        this.tipoMembresia = tipoMembresia;
    }
    
    // Métodos getter y setter para acceder y modificar los atributos
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getTipoMembresia() {
        return tipoMembresia;
    }

    public void setTipoMembresia(String tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public Rutina getRutina() {
        return rutina;
    }

    public void setRutina(Rutina rutina) {
        this.rutina = rutina;
    }
}