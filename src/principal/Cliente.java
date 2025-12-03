package principal;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Cliente extends Persona {
    private LocalDate fechaAlta;
    private HashMap<String, Entrenamiento> entrenamientos;
    private static int contadorEntrenamientos = 100;

    public Cliente(String dni, String nombre, LocalDate fechaAlta) {
        super(dni, nombre);
        this.fechaAlta = fechaAlta;
        this.entrenamientos = new HashMap<>();
    }

    public void agregarEntrenamiento(Entrenamiento entrenamiento) {
        String codigo = "WOD-" + contadorEntrenamientos++;
        entrenamientos.put(codigo, entrenamiento);
    }

    public HashMap<String, Entrenamiento> getEntrenamientos() {
        return entrenamientos;
    }

    @Override
    public void visualizar() {
        System.out.println("Cliente: " + nombre + " (DNI: " + dni + ")");
        System.out.println("  Fecha Alta: " + fechaAlta);
        System.out.println("  Entrenamientos:");
        if (entrenamientos.isEmpty()) {
            System.out.println("    Ninguno.");
        } else {
            for (Map.Entry<String, Entrenamiento> entry : entrenamientos.entrySet()) {
                System.out.println("    [" + entry.getKey() + "] " + entry.getValue());
            }
        }
    }
}

