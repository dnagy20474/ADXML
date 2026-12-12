package ud2.practica2;

import java.sql.*;
import java.time.*;
import java.util.*;

/**
 * Contiene las operaciones que se realizan sobre la base de datos.
 * Se usan consultas preparadas para evitar errores con los datos
 * introducidos por teclado y reducir el riesgo de inyección SQL.
 */
public class GestionBiblioteca {

    // Opción 1: muestra los libros posteriores a un año determinado.
    public void mostrarLibrosDesdeFecha(int anio) throws SQLException {
        // Seleccionamos los campos que necesitamos y filtramos por el año indicado.
        // El símbolo ? se sustituye por el valor de anio mediante setInt().
        String sql = "SELECT id_libro, titulo, isbn, anio_publicacion, id_autor, disponible "
                   + "FROM libros WHERE anio_publicacion > ? ORDER BY anio_publicacion";

        // Abrimos la conexión y la cerramos automáticamente al terminar el bloque.
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, anio);

            // ResultSet contiene las filas que devuelve la consulta SELECT.
            try (ResultSet rs = ps.executeQuery()) {
                // Sirve para saber si la consulta ha devuelto algún registro.
                boolean hayDatos = false;

                // Avanzamos por los resultados, una fila cada vez.
                while (rs.next()) {
                    hayDatos = true;
                    System.out.printf("%d | %s | ISBN: %s | Año: %d | Autor: %d | Disponible: %s%n",
                            rs.getInt("id_libro"), rs.getString("titulo"),
                            rs.getString("isbn"), rs.getInt("anio_publicacion"),
                            rs.getInt("id_autor"), rs.getBoolean("disponible") ? "Sí" : "No");
                }

                if (!hayDatos) System.out.println("No se han encontrado libros para ese año.");
            }
        }
    }

    // Opción 2: inserta un libro nuevo.
    public void insertarLibro(String titulo, String isbn, int anio, int idAutor)
            throws SQLException {

        // Insertamos los datos del nuevo libro. El ID se genera automáticamente en MySQL.
        String sql = "INSERT INTO libros (titulo, isbn, anio_publicacion, id_autor) VALUES (?, ?, ?, ?)";

        // Abrimos la conexión y la cerramos automáticamente al terminar el bloque.
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, titulo);
            ps.setString(2, isbn);
            ps.setInt(3, anio);
            ps.setInt(4, idAutor);

            // Ejecuta INSERT, UPDATE o DELETE; devuelve el número de filas afectadas.
            ps.executeUpdate();
            System.out.println("Libro insertado correctamente.");
        }
    }

    // Opción 3: cambia el autor asociado a un libro.
    public void modificarAutorLibro(int idLibro, int idAutor) throws SQLException {
        // Actualizamos solamente el autor del libro cuyo ID coincide.
        String sql = "UPDATE libros SET id_autor = ? WHERE id_libro = ?";

        // Abrimos la conexión y la cerramos automáticamente al terminar el bloque.
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idAutor);
            ps.setInt(2, idLibro);
            int filas = ps.executeUpdate();

            if (filas == 0) System.out.println("No existe ningún libro con ese identificador.");
            else System.out.println("Autor del libro actualizado correctamente.");
        }
    }

    // Opción 4: elimina un libro. Las claves foráneas impedirán borrar
    // un libro que ya tenga préstamos o movimientos históricos asociados.
    public void eliminarLibro(int idLibro) throws SQLException {
        // Borramos el libro indicado. La base de datos comprobará sus relaciones.
        String sql = "DELETE FROM libros WHERE id_libro = ?";

        // Abrimos la conexión y la cerramos automáticamente al terminar el bloque.
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idLibro);
            int filas = ps.executeUpdate();

            if (filas == 0) System.out.println("No existe ningún libro con ese identificador.");
            else System.out.println("Libro eliminado correctamente.");
        }
    }

    // Opción 5: listado de préstamos con título, autor y persona.
    public void listarPrestamos() throws SQLException {
        // Unimos las tablas relacionadas para mostrar los datos completos del préstamo.
        // Los JOIN relacionan cada préstamo con su usuario, detalle, libro y autor.
        String sql = "SELECT p.id_prestamo, p.fecha_prestamo, p.estado, "
                + "l.titulo, a.nombre AS autor, u.nombre AS usuario "
                + "FROM prestamos p "
                + "JOIN usuarios u ON p.id_usuario = u.id_usuario "
                + "JOIN detalles_prestamo d ON p.id_prestamo = d.id_prestamo "
                + "JOIN libros l ON d.id_libro = l.id_libro "
                + "JOIN autores a ON l.id_autor = a.id_autor "
                + "ORDER BY p.fecha_prestamo DESC, p.id_prestamo";

        // Abrimos la conexión y la cerramos automáticamente al terminar el bloque.
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            // Sirve para saber si la consulta ha devuelto algún registro.
            boolean hayDatos = false;

            // Avanzamos por los resultados, una fila cada vez.
            while (rs.next()) {
                hayDatos = true;
                System.out.printf("Préstamo %d | %s | %s | Libro: %s | Autor: %s | Usuario: %s%n",
                        rs.getInt("id_prestamo"), rs.getDate("fecha_prestamo"),
                        rs.getString("estado"), rs.getString("titulo"),
                        rs.getString("autor"), rs.getString("usuario"));
            }

            if (!hayDatos) System.out.println("Todavía no hay préstamos registrados.");
        }
    }

    // Opción 6: cuenta cuántos libros tiene cada autor.
    public void contarLibrosPorAutor() throws SQLException {
        // LEFT JOIN permite que también aparezcan los autores que todavía no tienen libros.
        // COUNT cuenta los libros asociados a cada autor.
        String sql = "SELECT a.id_autor, a.nombre, COUNT(l.id_libro) AS total "
                + "FROM autores a LEFT JOIN libros l ON a.id_autor = l.id_autor "
                + "GROUP BY a.id_autor, a.nombre ORDER BY a.nombre";

        // Abrimos la conexión y la cerramos automáticamente al terminar el bloque.
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Avanzamos por los resultados, una fila cada vez.
            while (rs.next()) {
                System.out.printf("Autor %d - %s: %d libro(s)%n",
                        rs.getInt("id_autor"), rs.getString("nombre"), rs.getInt("total"));
            }
        }
    }

    // Opción 7: devuelve una lista de libros cuyo autor coincide con el texto.
    public List<Libro> buscarPorAutor(String autor) throws SQLException {
        // Lista donde guardaremos los libros encontrados.
        List<Libro> libros = new ArrayList<>();
        // LIKE permite buscar por el nombre completo o por una parte del nombre del autor.
        String sql = "SELECT l.id_libro, l.titulo, l.isbn, l.anio_publicacion, "
                + "l.id_autor, l.disponible FROM libros l "
                + "JOIN autores a ON l.id_autor = a.id_autor "
                + "WHERE a.nombre LIKE ? ORDER BY l.titulo";

        // Abrimos la conexión y la cerramos automáticamente al terminar el bloque.
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + autor + "%");

            // ResultSet contiene las filas que devuelve la consulta SELECT.
            try (ResultSet rs = ps.executeQuery()) {
                // Avanzamos por los resultados, una fila cada vez.
                while (rs.next()) {
                    libros.add(new Libro(rs.getInt("id_libro"), rs.getString("titulo"),
                            rs.getString("isbn"), rs.getInt("anio_publicacion"),
                            rs.getInt("id_autor"), rs.getBoolean("disponible")));
                }
            }
        }

        return libros;
    }

    // Opción 8: ejecuta el procedimiento almacenado con CallableStatement.
    public List<Libro> ejecutarProcedimiento(String autor) throws SQLException {
        // Lista donde guardaremos los libros encontrados.
        List<Libro> libros = new ArrayList<>();

        // Abrimos la conexión y la cerramos automáticamente al terminar el bloque.
        // CallableStatement se utiliza para ejecutar procedimientos almacenados de MySQL.
        // El nombre debe coincidir con el procedimiento creado desde el archivo .sql.
        try (Connection con = Conexion.obtenerConexion();
             CallableStatement cs = con.prepareCall("{CALL libros_de_un_autor(?)}")) {
            cs.setString(1, autor);
            try (ResultSet rs = cs.executeQuery()) {

                // Avanzamos por los resultados, una fila cada vez.
                while (rs.next()) {
                    libros.add(new Libro(rs.getInt("id_libro"), rs.getString("titulo"),
                            rs.getString("isbn"), rs.getInt("anio_publicacion"),
                            rs.getInt("id_autor"), true));
                }
            }
        }

        return libros;
    }

    /**
     * Opción 9: crea un préstamo completo en una única transacción.
     * El trigger de la base de datos registra el movimiento PRESTAMO
     * al insertar cada detalle, por lo que no lo insertamos otra vez.
     */
    public void crearPrestamo(int idUsuario, List<Integer> idsLibros,
                              LocalDate fechaDevolucionPrevista) throws SQLException {
        if (idsLibros == null || idsLibros.isEmpty()) {
            throw new IllegalArgumentException("Debes indicar al menos un libro.");
        }

        // Consulta para crear la cabecera del préstamo (usuario y datos generales).
        String sqlPrestamo = "INSERT INTO prestamos (id_usuario) VALUES (?)";
        // Consulta para añadir cada libro a la tabla de detalles del préstamo.
        String sqlDetalle = "INSERT INTO detalles_prestamo "
                + "(id_prestamo, id_libro, fecha_devolucion_prevista) VALUES (?, ?, ?)";
        // La condición disponible = TRUE evita prestar dos veces el mismo libro.
        String sqlDisponibilidad = "UPDATE libros SET disponible = FALSE "
                + "WHERE id_libro = ? AND disponible = TRUE";

        try (Connection con = Conexion.obtenerConexion()) {
            // Desactivamos el guardado automático para controlar la transacción manualmente.
            con.setAutoCommit(false);

            try {
                // Guardaremos aquí el ID que MySQL genere para la cabecera del préstamo.
                int idPrestamo;

                // Paso A: creamos la cabecera del préstamo.
                try (PreparedStatement ps = con.prepareStatement(
                        sqlPrestamo, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, idUsuario);
                    // Ejecuta INSERT, UPDATE o DELETE; devuelve el número de filas afectadas.
                    ps.executeUpdate();

                    try (ResultSet claves = ps.getGeneratedKeys()) {

                        if (!claves.next()) {
                            throw new SQLException("No se ha podido obtener el ID del préstamo.");
                        }

                        idPrestamo = claves.getInt(1);
                    }
                }

                // Paso B y C: insertamos cada detalle y marcamos su libro
                // como no disponible. Todo sigue dentro de la transacción.
                // Recorremos todos los libros indicados para incluirlos en el mismo préstamo.
                for (int idLibro : idsLibros) {

                    try (PreparedStatement ps = con.prepareStatement(sqlDetalle)) {
                        ps.setInt(1, idPrestamo);
                        ps.setInt(2, idLibro);
                        ps.setDate(3, java.sql.Date.valueOf(fechaDevolucionPrevista));

                        // Ejecuta INSERT, UPDATE o DELETE; devuelve el número de filas afectadas.
                        ps.executeUpdate();
                    }

                    try (PreparedStatement ps = con.prepareStatement(sqlDisponibilidad)) {
                        ps.setInt(1, idLibro);
                        int filas = ps.executeUpdate();

                        if (filas != 1) {
                            throw new SQLException("El libro " + idLibro
                                    + " no existe o ya no está disponible.");
                        }
                    }

                    // El trigger registrar_prestamo_historico crea el histórico.
                }

                // Si todo ha funcionado, guardamos todos los cambios.
                con.commit();
                System.out.println("Préstamo creado correctamente. Número: " + idPrestamo);

            } catch (SQLException | RuntimeException e) {
                // Si falla cualquier paso, deshacemos cabecera, detalles,
                // cambios de disponibilidad y movimientos del trigger.
                try {
                    // Deshacemos los cambios si algo falla para no dejar un préstamo incompleto.
                    con.rollback();
                } catch (SQLException errorRollback) {
                    e.addSuppressed(errorRollback);
                }
                throw e;

            } finally {
                try {
                    con.setAutoCommit(true);

                } catch (SQLException e) {
                    System.err.println("Aviso: no se pudo restaurar autoCommit: " + e.getMessage());
                }
            }
        }
    }

    // Realiza la operación indicada utilizando los datos recibidos como parámetros.
    private static void imprimirLibros(List<Libro> libros) {
        if (libros.isEmpty()) {
            System.out.println("No se han encontrado libros.");
            return;
        }

        for (Libro libro : libros) System.out.println(libro);
    }

    // Realiza la operación indicada utilizando los datos recibidos como parámetros.
    public void mostrarResultadoBusqueda(List<Libro> libros) {
        imprimirLibros(libros);
    }
}