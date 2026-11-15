package ud1.practica1.tasca2;

public class Alumno {

    // Datos personales del alumno.
    private int idAlumno;
    private String nombre;
    private String apellido;
    private int edad;
    private String telefono;
    private String email;
    private String direccion;
    private String cp;
    private String provincia;
    private String pais;

    // Constructor con los 10 campos que contiene el CSV.
    public Alumno(int idAlumno, String nombre, String apellido, int edad,
                  String telefono, String email, String direccion,
                  String cp, String provincia, String pais) {

        this.idAlumno = idAlumno;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.cp = cp;
        this.provincia = provincia;
        this.pais = pais;
    }

    // Getters y setters para acceder y modificar los atributos.
    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        this.cp = cp;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    // Método para mostrar todos los datos del alumno.
    @Override
    public String toString() {
        return "ID: " + idAlumno +
                "\nNombre: " + nombre +
                "\nApellido: " + apellido +
                "\nEdad: " + edad +
                "\nTeléfono: " + telefono +
                "\nEmail: " + email +
                "\nDirección: " + direccion +
                "\nCódigo postal: " + cp +
                "\nProvincia: " + provincia +
                "\nPaís: " + pais;
    }
}