package ud1.practica1.tasca4;

public class Test {

    public static void main(String[] args) {

        // Creamos un objeto de la clase Lector_JSON_XML.
        // Esta clase contiene el menú y todas las operaciones
        // necesarias para gestionar los alumnos.
        Lector_JSON_XML lector = new Lector_JSON_XML();

        // Llamamos al método menu() para iniciar el programa.
        // El menú se repetirá hasta que el usuario seleccione la opción de salir.
        lector.menu();
    }
}