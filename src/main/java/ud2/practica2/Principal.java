package ud2.practica2;

import java.sql.*;
import java.time.*;
import java.time.format.*;
import java.util.*;

/** Clase principal: controla el menú y pide los datos al usuario. */
public class Principal {

    private static final Scanner teclado = new Scanner(System.in);
    private static final Menu menu = new Menu();
    private static final GestionBiblioteca gestion = new GestionBiblioteca();

    // Punto de entrada del programa. Desde aquí se muestra el menú y se gestionan las opciones.
    public static void main(String[] args) {
        int opcion;

        do {
            menu.mostrarMenu();
            // Leemos la opción elegida y comprobamos que sea un número.
            opcion = leerEntero("Elige una opción: ");

            try {
                // Según el número introducido, llamamos al método correspondiente.
                switch (opcion) {
                    case 1 -> opcionUno();
                    case 2 -> opcionDos();
                    case 3 -> opcionTres();
                    case 4 -> opcionCuatro();
                    case 5 -> gestion.listarPrestamos();
                    case 6 -> gestion.contarLibrosPorAutor();
                    case 7 -> opcionSiete();
                    case 8 -> opcionOcho();
                    case 9 -> opcionNueve();
                    case 0 -> System.out.println("Saliendo del programa. ¡Hasta pronto!");
                    default -> System.out.println("Opción incorrecta. Elige un número del 0 al 9.");
                }
            } catch (SQLException e) {
                mostrarErrorSQL(e);
            } catch (IllegalArgumentException e) {
                System.out.println("Dato incorrecto: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Se ha producido un error: " + e.getMessage());
            }

            if (opcion != 0) {
                System.out.println("\nPulsa ENTER para continuar...");
                teclado.nextLine();
            }
        } while (opcion != 0);

        // Cerramos el Scanner al salir del programa.
        teclado.close();
    }

    // Gestiona los datos necesarios para ejecutar esta opción del menú.
    private static void opcionUno() throws SQLException {
        int anio = leerEntero("Mostrar libros publicados después del año: ");

        if (anio < 1 || anio > LocalDate.now().getYear()) {
            throw new IllegalArgumentException("El año debe estar entre 1 y el año actual.");
        }

        gestion.mostrarLibrosDesdeFecha(anio);
    }

    // Gestiona los datos necesarios para ejecutar esta opción del menú.
    private static void opcionDos() throws SQLException {
        String titulo = leerTexto("Título: ");
        String isbn = leerTexto("ISBN: ");
        int anio = leerEntero("Año de publicación: ");
        int idAutor = leerEntero("ID del autor: ");

        if (anio < 1 || anio > LocalDate.now().getYear()) {
            throw new IllegalArgumentException("El año de publicación no puede ser futuro ni menor que 1.");
        }

        gestion.insertarLibro(titulo, isbn, anio, idAutor);
    }

    // Gestiona los datos necesarios para ejecutar esta opción del menú.
    private static void opcionTres() throws SQLException {
        int idLibro = leerEntero("ID del libro: ");
        int idAutor = leerEntero("Nuevo ID del autor: ");

        gestion.modificarAutorLibro(idLibro, idAutor);
    }

    // Gestiona los datos necesarios para ejecutar esta opción del menú.
    private static void opcionCuatro() throws SQLException {
        int idLibro = leerEntero("ID del libro que quieres eliminar: ");
        System.out.print("¿Seguro que quieres eliminarlo? (S/N): ");
        String respuesta = teclado.nextLine().trim();

        if (respuesta.equalsIgnoreCase("S")) gestion.eliminarLibro(idLibro);
        else System.out.println("Operación cancelada.");
    }

    // Gestiona los datos necesarios para ejecutar esta opción del menú.
    private static void opcionSiete() throws SQLException {
        String autor = leerTexto("Nombre o parte del nombre del autor: ");
        gestion.mostrarResultadoBusqueda(gestion.buscarPorAutor(autor));
    }

    // Gestiona los datos necesarios para ejecutar esta opción del menú.
    private static void opcionOcho() throws SQLException {
        String autor = leerTexto("Nombre o parte del nombre del autor: ");
        gestion.mostrarResultadoBusqueda(gestion.ejecutarProcedimiento(autor));
    }

    // Gestiona los datos necesarios para ejecutar esta opción del menú.
    private static void opcionNueve() throws SQLException {
        int idUsuario = leerEntero("ID del usuario que realiza el préstamo: ");
        int cantidad = leerEntero("¿Cuántos libros se lleva?: ");

        if (cantidad < 1 || cantidad > 20) {
            throw new IllegalArgumentException("La cantidad debe estar entre 1 y 20.");
        }

        List<Integer> libros = new ArrayList<>();

        for (int i = 1; i <= cantidad; i++) {
            int idLibro = leerEntero("ID del libro " + i + ": ");

            if (libros.contains(idLibro)) {
                throw new IllegalArgumentException("No puedes indicar dos veces el mismo libro.");
            }

            libros.add(idLibro);
        }

        LocalDate fechaPrevista = leerFecha("Fecha prevista de devolución (AAAA-MM-DD): ");

        if (fechaPrevista.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de devolución no puede estar en el pasado.");
        }

        gestion.crearPrestamo(idUsuario, libros, fechaPrevista);
    }

    // Rutina común para leer números enteros sin que el programa se cierre
    // si el usuario escribe letras por error.
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();

            try {
                // Convertimos el texto a entero cuando el formato es correcto.
                return Integer.parseInt(texto);

            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un número entero.");
            }
        }
    }

    // Solicita un dato por teclado y comprueba que tenga el formato esperado.
    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();

            if (!texto.isEmpty()) return texto;
            System.out.println("Este campo no puede quedar vacío.");
        }
    }

    // Solicita un dato por teclado y comprueba que tenga el formato esperado.
    private static LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();

            try {
                // Convierte la fecha escrita (AAAA-MM-DD) en un objeto LocalDate.
                return LocalDate.parse(texto);
            } catch (DateTimeParseException e) {
                System.out.println("Formato incorrecto. Utiliza AAAA-MM-DD, por ejemplo 2026-12-30.");
            }
        }
    }

    // Muestra un mensaje más claro según el tipo de error que devuelve MySQL.
    private static void mostrarErrorSQL(SQLException e) {
        String mensaje = e.getMessage() == null ? "" : e.getMessage();
        String mensajeMinusculas = mensaje.toLowerCase();

        System.out.println("No se ha podido completar la operación.");

        if (mensajeMinusculas.contains("duplicate") || mensajeMinusculas.contains("duplicado")) {
            System.out.println("Ya existe un registro con ese ISBN o correo electrónico.");
        } else if (mensajeMinusculas.contains("foreign key") || mensajeMinusculas.contains("constraint")) {
            System.out.println("Hay una relación con otro registro. Comprueba los IDs o si el libro tiene préstamos.");
        } else if (mensajeMinusculas.contains("año de publicación") || mensajeMinusculas.contains("futuro")) {
            System.out.println("El año de publicación no puede ser posterior al año actual.");
        } else if (mensajeMinusculas.contains("usuario debe tener")) {
            System.out.println("El usuario debe ser mayor de edad.");
        } else if (mensajeMinusculas.contains("no está disponible")) {
            System.out.println("Uno de los libros ya no está disponible. No se ha guardado el préstamo.");
        } else if (mensajeMinusculas.contains("access denied")) {
            System.out.println("No se ha podido iniciar sesión en MySQL. Revisa usuario y contraseña en Conexion.java.");
        } else if (mensajeMinusculas.contains("unknown column") || mensajeMinusculas.contains("doesn't exist")) {
            System.out.println("Falta ejecutar los archivos SQL de preparación o el nombre de una columna no coincide.");
        } else {
            System.out.println("Detalle de MySQL: " + mensaje);
        }

        System.out.println("Código SQL: " + e.getErrorCode() + " | Estado: " + e.getSQLState());
    }
}