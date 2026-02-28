// Clase que representa a un usuario de la biblioteca
public class Usuario {

    // Atributos privados del usuario
    private String nombre;
    private int id;
    private int prestamosActivos;

    // Constructor que inicializa los datos del usuario
    public Usuario(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
        this.prestamosActivos = 0; // Al inicio no tiene préstamos
    }

    // Método que devuelve la cantidad de préstamos activos
    public int getPrestamosActivos() {
        return prestamosActivos;
    }

    // Método que valida si el usuario puede pedir otro libro
    // Máximo permitido: 2 préstamos
    public boolean puedePrestar() {
        return prestamosActivos < 2;
    }

    // Método que incrementa el contador de préstamos
    public void agregarPrestamo() {
        prestamosActivos++;
    }

    // Método que disminuye el contador al devolver un libro
    public void devolverPrestamo() {
        prestamosActivos--;
    }

    // Devuelve los datos del usuario en texto
    public String toString() {
        return "Usuario: " + nombre + " | ID: " + id + " | Préstamos activos: " + prestamosActivos;
    }
}