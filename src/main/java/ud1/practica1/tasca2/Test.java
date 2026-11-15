package ud1.practica1.tasca2;

public class Test {

    public static void main(String[] args) {

        // Creamos el objeto que gestiona el fichero CSV.
        // Al crear el objeto, se cargan automáticamente los alumnos.
        LeerCSV gf = new LeerCSV();

        // Mostramos el menú principal.
        gf.menu();
    }
}