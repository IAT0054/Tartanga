package principal;

public class Trabajador extends Persona {
    private String usuario;
    private String contrasena;
    private String cargo;

    public Trabajador(String dni, String nombre, String usuario, String contrasena, String cargo) {
        super(dni, nombre);
        this.usuario = usuario;
        this.contrasena = contrasena;
        setCargo(cargo);
    }

    public void setCargo(String cargo) {
        if (cargo.equalsIgnoreCase("monitor") || cargo.equalsIgnoreCase("recepcionista")) {
            this.cargo = cargo.toLowerCase();
        } else {
            throw new IllegalArgumentException("Cargo debe ser 'monitor' o 'recepcionista'");
        }
    }

    @Override
    public void visualizar() {
        System.out.println("Trabajador: " + nombre + " (DNI: " + dni + ")");
        System.out.println("  Usuario: " + usuario);
        System.out.println("  Cargo: " + cargo);
    }
}
