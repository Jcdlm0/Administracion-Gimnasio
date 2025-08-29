/*
 CC2008 – POO
 22/08/2025
 Autor: Julio César de León Molina
 Descripción: Reserva de salones de evento 
 Clase Entrenador
*/
public class Entrenador {
    private String nombre;
    private int id;
    private String especialidad;

    //Crear un nuevo entrenador del gimnasio
    public Entrenador(String nombre, int id, String especialidad) {
        this.nombre = nombre;
        this.id = id;
        this.especialidad = especialidad;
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

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}