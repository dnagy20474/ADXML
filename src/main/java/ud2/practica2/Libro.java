package ud2.practica2;

/** Representa un libro de la biblioteca. */
public class Libro {

    // Identificador del libro.
    private int idLibro;
    // Título del libro.
    private String titulo;
    // Código ISBN del libro.
    private String isbn;
    // Año en el que se publicó el libro.
    private int anioPublicacion;
    // Identificador del autor en la base de datos.
    private int idAutor;
    // Indica si el libro se puede prestar.
    private boolean disponible;

    public Libro(int idLibro, String titulo, String isbn, int anioPublicacion,
                 int idAutor, boolean disponible) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.isbn = isbn;
        this.anioPublicacion = anioPublicacion;
        this.idAutor = idAutor;
        this.disponible = disponible;
    }

    // Devuelve el valor del atributo indicado.
    public int getIdLibro() { return idLibro; }
    // Permite modificar el valor del atributo indicado.
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }
    // Devuelve el valor del atributo indicado.
    public String getTitulo() { return titulo; }
    // Permite modificar el valor del atributo indicado.
    public void setTitulo(String titulo) { this.titulo = titulo; }
    // Devuelve el valor del atributo indicado.
    public String getIsbn() { return isbn; }
    // Permite modificar el valor del atributo indicado.
    public void setIsbn(String isbn) { this.isbn = isbn; }
    // Devuelve el valor del atributo indicado.
    public int getAnioPublicacion() { return anioPublicacion; }
    // Permite modificar el valor del atributo indicado.
    public void setAnioPublicacion(int anioPublicacion) { this.anioPublicacion = anioPublicacion; }
    // Devuelve el valor del atributo indicado.
    public int getIdAutor() { return idAutor; }
    // Permite modificar el valor del atributo indicado.
    public void setIdAutor(int idAutor) { this.idAutor = idAutor; }
    // Devuelve el valor del atributo indicado.
    public boolean isDisponible() { return disponible; }
    // Permite modificar el valor del atributo indicado.
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    // Prepara una representación del objeto en forma de texto para poder mostrarlo.
    public String toString() {
        return "ID: " + idLibro + " | " + titulo + " | ISBN: " + isbn
                + " | Año: " + anioPublicacion + " | Autor ID: " + idAutor
                + " | Disponible: " + (disponible ? "Sí" : "No");
    }
}