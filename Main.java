// Clase principal donde se ejecuta el programa
public class Main {
    public static void main(String[] args) {

        // Se crea un objeto biblioteca
        Biblioteca biblio = new Biblioteca();

        // Se agregan libros al sistema
        biblio.agregarLibro(new Libro("Java Básico", "Deitel", 3));
        biblio.agregarLibro(new Libro("POO Avanzado", "Gamma", 2));

        // Se agregan usuarios
        biblio.agregarUsuario(new Usuario("Ana", 1));
        biblio.agregarUsuario(new Usuario("Luis", 2));

        // Se muestran los libros disponibles
        System.out.println("Libros disponibles:");
        biblio.mostrarLibros();

        // Se muestran los usuarios
        System.out.println("\nUsuarios registrados:");
        biblio.mostrarUsuarios();

        // Se realizan préstamos
        System.out.println("\nRealizando préstamos");
        biblio.prestarLibro(0, 0);
        biblio.prestarLibro(1, 0);
        biblio.prestarLibro(0, 1);

        // Se muestran los libros después de los préstamos
        System.out.println("\nLibros después de los préstamos:");
        biblio.mostrarLibros();

        // Se muestran los préstamos realizados
        System.out.println("\nPréstamos registrados:");
        biblio.mostrarPrestamos();
    }
}