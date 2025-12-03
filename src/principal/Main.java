package principal;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
       
        Cliente cliente = new Cliente("12345678A", "Juan Perez", LocalDate.of(2023, 1, 15));

       
        cliente.agregarEntrenamiento(new Entrenamiento(LocalDate.of(2023, 10, 1), "Sentadillas", 10));
        cliente.agregarEntrenamiento(new Entrenamiento(LocalDate.of(2023, 10, 3), "Flexiones", 20));
        cliente.agregarEntrenamiento(new Entrenamiento(LocalDate.of(2023, 10, 5), "Dominadas", 5));

        
        System.out.println("--- Estado Inicial ---");
        cliente.visualizar();

        
        System.out.println("\n--- Modificando Fechas... ---");
        Iterator<Map.Entry<String, Entrenamiento>> iterator = cliente.getEntrenamientos().entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Entrenamiento> entry = iterator.next();
            Entrenamiento entrenamiento = entry.getValue();
            LocalDate fechaActual = entrenamiento.getFecha();
            entrenamiento.setFecha(fechaActual.plusDays(1));
        }

      
        System.out.println("\n--- Estado Final ---");
        cliente.visualizar();
    }
}
