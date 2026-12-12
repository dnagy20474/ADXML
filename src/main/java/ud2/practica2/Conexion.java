package ud2.practica2;

import java.sql.*;

/**
 * Esta clase centraliza la conexión con MySQL.
 * Así no tenemos que repetir los datos de conexión en cada consulta.
 */
public class Conexion {

    private static final String URL =
            // Introduzca su instancia de MySQL.
            "";

    // Ponga sus datos de la BD de MySQL primero.
    private static final String USUARIO = "";
    private static final String CLAVE = "";

    private Conexion() {
        // Evitamos crear objetos de esta clase.
    }

    // Abre y devuelve una conexión con la base de datos MySQL.
    public static Connection obtenerConexion() throws SQLException {
        // DriverManager utiliza estos datos para conectarse a MySQL.
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}