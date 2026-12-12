package ud2.practica2;

import java.time.*;

/** Representa un usuario registrado en la biblioteca. */
public class Usuario {

    // Identificador del usuario.
    private int idUsuario;
    // Nombre de la persona o del autor.
    private String nombre;
    // Correo electrónico del usuario.
    private String correo;
    // Fecha en la que se registró el usuario.
    private LocalDate fechaRegistro;
    // Fecha de nacimiento del usuario.
    private LocalDate fechaNacimiento;

    public Usuario(int idUsuario, String nombre, String correo,
                   LocalDate fechaRegistro, LocalDate fechaNacimiento) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.fechaRegistro = fechaRegistro;
        this.fechaNacimiento = fechaNacimiento;
    }

    // Devuelve el valor del atributo indicado.
    public int getIdUsuario() { return idUsuario; }
    // Permite modificar el valor del atributo indicado.
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    // Devuelve el valor del atributo indicado.
    public String getNombre() { return nombre; }
    // Permite modificar el valor del atributo indicado.
    public void setNombre(String nombre) { this.nombre = nombre; }
    // Devuelve el valor del atributo indicado.
    public String getCorreo() { return correo; }
    // Permite modificar el valor del atributo indicado.
    public void setCorreo(String correo) { this.correo = correo; }
    // Devuelve el valor del atributo indicado.
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    // Permite modificar el valor del atributo indicado.
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    // Devuelve el valor del atributo indicado.
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    // Permite modificar el valor del atributo indicado.
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
}