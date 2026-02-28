// Clase que representa un préstamo entre un libro y un usuario
public class Prestamo {

    // Atributos que relacionan libro y usuario
    private Libro libro;
    private Usuario usuario;

    // Constructor que asigna el libro y el usuario
    public Prestamo(Libro libro, Usuario usuario) {
        this.libro = libro;
        this.usuario = usuario;
    }

    // Muestra la información del préstamo
    public String toString() {
        return "Préstamo -> Libro: " + libro.getTitulo() + " | Usuario: " + usuario.toString();
    }
}