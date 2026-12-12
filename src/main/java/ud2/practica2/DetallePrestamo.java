package ud2.practica2;

import java.time.*;

/** Representa cada libro incluido dentro de un préstamo. */
public class DetallePrestamo {

    // Identificador del detalle del préstamo.
    private int idDetalle;
    // Identificador del préstamo.
    private int idPrestamo;
    // Identificador del libro.
    private int idLibro;
    // Fecha límite prevista para devolver el libro.
    private LocalDate fechaDevolucionPrevista;
    // Fecha en la que se devolvió realmente.
    private LocalDate fechaDevolucionReal;

    public DetallePrestamo(int idDetalle, int idPrestamo, int idLibro,
                           LocalDate fechaDevolucionPrevista, LocalDate fechaDevolucionReal) {
        this.idDetalle = idDetalle;
        this.idPrestamo = idPrestamo;
        this.idLibro = idLibro;
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    // Devuelve el valor del atributo indicado.
    public int getIdDetalle() { return idDetalle; }
    // Permite modificar el valor del atributo indicado.
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }
    // Devuelve el valor del atributo indicado.
    public int getIdPrestamo() { return idPrestamo; }
    // Permite modificar el valor del atributo indicado.
    public void setIdPrestamo(int idPrestamo) { this.idPrestamo = idPrestamo; }
    // Devuelve el valor del atributo indicado.
    public int getIdLibro() { return idLibro; }
    // Permite modificar el valor del atributo indicado.
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }
    // Devuelve el valor del atributo indicado.
    public LocalDate getFechaDevolucionPrevista() { return fechaDevolucionPrevista; }
    // Permite modificar el valor del atributo indicado.
    public void setFechaDevolucionPrevista(LocalDate fecha) { this.fechaDevolucionPrevista = fecha; }
    // Devuelve el valor del atributo indicado.
    public LocalDate getFechaDevolucionReal() { return fechaDevolucionReal; }
    // Permite modificar el valor del atributo indicado.
    public void setFechaDevolucionReal(LocalDate fecha) { this.fechaDevolucionReal = fecha; }
}