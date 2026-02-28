// Clase que representa un libro dentro del sistema de biblioteca
public class Libro {

    // Atributos privados (encapsulamiento)
    private String titulo;
    private String autor;
    private int cantidad;

    // Constructor que inicializa los datos del libro
    public Libro(String titulo, String autor, int cantidad) {
        this.titulo = titulo;
        this.autor = autor;
        this.cantidad = cantidad;
    }

    // Método que devuelve el título del libro
    public String getTitulo() {
        return titulo;
    }

    // Método que devuelve la cantidad disponible
    public int getCantidad() {
        return cantidad;
    }

    // Método para prestar un libro
    // Verifica si hay libros disponibles
    public boolean prestar() {
        if (cantidad > 0) {
            cantidad--; // Disminuye la cantidad
            return true;
        }
        return false; // No hay libros disponibles
    }

    // Método para devolver un libro
    public void devolver() {
        cantidad++; // Incrementa la cantidad disponible
    }

    // Método que devuelve la información del libro en forma de texto
    public String toString() {
        return "Libro: " + titulo + " | Autor: " + autor + " | Disponibles: " + cantidad;
    }
}