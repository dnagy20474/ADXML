package ud2.practica2;

import java.time.*;

/** Representa la cabecera de un préstamo. */
public class Prestamo {

    // Identificador del préstamo.
    private int idPrestamo;
    // Día en el que se realiza el préstamo.
    private LocalDate fechaPrestamo;
    // Estado actual del préstamo.
    private String estado;
    // Identificador del usuario.
    private int idUsuario;

    public Prestamo(int idPrestamo, LocalDate fechaPrestamo, String estado, int idUsuario) {
        this.idPrestamo = idPrestamo;
        this.fechaPrestamo = fechaPrestamo;
        this.estado = estado;
        this.idUsuario = idUsuario;
    }

    // Devuelve el valor del atributo indicado.
    public int getIdPrestamo() { return idPrestamo; }
    // Permite modificar el valor del atributo indicado.
    public void setIdPrestamo(int idPrestamo) { this.idPrestamo = idPrestamo; }
    // Devuelve el valor del atributo indicado.
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    // Permite modificar el valor del atributo indicado.
    public void setFechaPrestamo(LocalDate fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }
    // Devuelve el valor del atributo indicado.
    public String getEstado() { return estado; }
    // Permite modificar el valor del atributo indicado.
    public void setEstado(String estado) { this.estado = estado; }
    // Devuelve el valor del atributo indicado.
    public int getIdUsuario() { return idUsuario; }
    // Permite modificar el valor del atributo indicado.
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
}