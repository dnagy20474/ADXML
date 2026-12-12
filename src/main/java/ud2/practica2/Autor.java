package ud2.practica2;

/** Representa un registro de la tabla autores. */
public class Autor {

    // Identificador del autor en la base de datos.
    private int idAutor;
    // Nombre de la persona o del autor.
    private String nombre;
    // País o nacionalidad del autor.
    private String nacionalidad;

    public Autor(int idAutor, String nombre, String nacionalidad) {
        this.idAutor = idAutor;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    // Devuelve el valor del atributo indicado.
    public int getIdAutor() { return idAutor; }
    // Permite modificar el valor del atributo indicado.
    public void setIdAutor(int idAutor) { this.idAutor = idAutor; }
    // Devuelve el valor del atributo indicado.
    public String getNombre() { return nombre; }
    // Permite modificar el valor del atributo indicado.
    public void setNombre(String nombre) { this.nombre = nombre; }
    // Devuelve el valor del atributo indicado.
    public String getNacionalidad() { return nacionalidad; }
    // Permite modificar el valor del atributo indicado.
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
}