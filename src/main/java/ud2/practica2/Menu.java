package ud2.practica2;

/** Muestra las opciones disponibles del programa. */
public class Menu {

    // Muestra por pantalla las opciones que puede elegir el usuario.
    public void mostrarMenu() {
        System.out.println("""
                ==============================
                    MENÚ DE LA BIBLIOTECA
                ==============================
                1. Mostrar libros publicados después de una fecha
                2. Insertar un libro
                3. Modificar el autor de un libro
                4. Eliminar un libro
                5. Listado de préstamos
                6. Número de libros por autor
                7. Buscar libros por autor
                8. Ejecutar procedimiento de libros por autor
                9. Crear un préstamo
                0. Salir
                ==============================
                """);
    }
}