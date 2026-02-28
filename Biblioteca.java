import java.util.ArrayList;

// Clase principal que administra todo el sistema
public class Biblioteca {

    // Listas dinámicas para almacenar libros, usuarios y préstamos
    private ArrayList<Libro> libros = new ArrayList<>();
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Prestamo> prestamos = new ArrayList<>();

    // Método para agregar un libro a la biblioteca
    public void agregarLibro(Libro l) {
        libros.add(l);
    }

    // Método para registrar un usuario
    public void agregarUsuario(Usuario u) {
        usuarios.add(u);
    }

    // Método para realizar un préstamo
    public void prestarLibro(int indexLibro, int indexUsuario) {

        // Obtiene el libro y el usuario seleccionados
        Libro l = libros.get(indexLibro);
        Usuario u = usuarios.get(indexUsuario);

        // Valida disponibilidad y límite de préstamos
        if (l.getCantidad() > 0 && u.puedePrestar()) {
            l.prestar(); // Reduce la cantidad del libro
            u.agregarPrestamo(); // Incrementa préstamos del usuario
            prestamos.add(new Prestamo(l, u)); // Registra el préstamo
            System.out.println("Préstamo realizado correctamente");
        } else {
            System.out.println("No se pudo realizar el préstamo");
        }
    }

    // Muestra todos los libros
    public void mostrarLibros() {
        for (Libro l : libros) {
            System.out.println(l);
        }
    }

    // Muestra todos los usuarios
    public void mostrarUsuarios() {
        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }

    // Muestra todos los préstamos
    public void mostrarPrestamos() {
        for (Prestamo p : prestamos) {
            System.out.println(p);
        }
    }
}