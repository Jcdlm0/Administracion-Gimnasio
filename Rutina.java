/*
 CC2008 – POO
 22/08/2025
 Autor: Julio César de León Molina
 Descripción: Reserva de salones de evento 
 Clase Rutina
*/
public class Rutina {
    private int id;
    private String descripcion;
    private int duracion;
    private boolean activa;

    //Crear una nueva rutina de ejercicios
    public Rutina(int id, String descripcion, int duracion) {
        this.id = id;
        this.descripcion = descripcion;
        this.duracion = duracion;
        this.activa = true;
    }

    // Métodos getter y setter para acceder y modificar los atributos
    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}