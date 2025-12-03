package principal;

import java.time.LocalDate;

public class Entrenamiento {
    private LocalDate fecha;
    private String nombreEjercicio;
    private int numeroRepeticiones;

    public Entrenamiento(LocalDate fecha, String nombreEjercicio, int numeroRepeticiones) {
        this.fecha = fecha;
        this.nombreEjercicio = nombreEjercicio;
        this.numeroRepeticiones = numeroRepeticiones;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getNombreEjercicio() {
        return nombreEjercicio;
    }

    public int getNumeroRepeticiones() {
        return numeroRepeticiones;
    }

    @Override
    public String toString() {
        return "Fecha: " + fecha + ", Ejercicio: " + nombreEjercicio + ", Reps: " + numeroRepeticiones;
    }
}
