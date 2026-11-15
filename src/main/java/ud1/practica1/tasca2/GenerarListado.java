package ud1.practica1.tasca2;

import java.io.*;
import java.util.*;

public class GenerarListado {

    // Objeto Random para generar datos aleatorios.
    static Random r = new Random();

    // Array con los nombres disponibles.
    static String[] nombres = {
            "Juan", "María", "Carlos", "Lucía", "Pedro",
            "Ana", "Miguel", "Laura", "David", "Sofía"
    };

    // Array con los apellidos disponibles.
    static String[] apellidos = {
            "García", "Martínez", "López", "Sánchez", "Pérez",
            "Gómez", "Fernández", "Rodríguez", "Navarro", "Torres"
    };

    // Array con las provincias disponibles.
    static String[] provincias = {
            "Madrid", "Barcelona", "Valencia", "Sevilla",
            "Málaga", "Palma", "Bilbao", "Alicante"
    };

    // Array donde guardaremos los datos generados.
    static String[] datos;

    // Método para generar los datos aleatorios.
    public static void generarDatos() {

        Scanner teclado = new Scanner(System.in);

        int numAlumnos;

        // Pedimos el número de alumnos y comprobamos que sea correcto.
        while (true) {

            System.out.print("Introduce el número de alumnos que tendrá el CSV: ");

            if (teclado.hasNextInt()) {

                numAlumnos = teclado.nextInt();
                teclado.nextLine();

                if (numAlumnos > 0 && numAlumnos <= 10000) {
                    break;
                }

                System.out.println("ERROR: Introduce un número entre 1 y 10000.");

            } else {

                // Eliminamos la entrada incorrecta.
                teclado.nextLine();

                System.out.println("ERROR: Tienes que introducir un número entero.");
            }
        }

        // Creamos el array con el tamaño indicado.
        datos = new String[numAlumnos];

        // Recorremos el array para generar cada alumno.
        for (int i = 0; i < numAlumnos; i++) {

            // El ID empieza en 1 y aumenta en cada alumno.
            int id = i + 1;

            // Seleccionamos un nombre aleatorio.
            String nombre = nombres[r.nextInt(nombres.length)];

            // Seleccionamos dos apellidos aleatorios.
            String apellido1 = apellidos[r.nextInt(apellidos.length)];
            String apellido2 = apellidos[r.nextInt(apellidos.length)];

            // Generamos una edad entre 16 y 25 años.
            int edad = r.nextInt(10) + 16;

            // Generamos un teléfono de 9 dígitos que empieza por 6.
            String telefono = "6" + (10000000 + r.nextInt(90000000));

            // Generamos el correo electrónico.
            String email = nombre.toLowerCase()
                    + apellido1.toLowerCase()
                    + "@gmail.com";

            // Generamos una dirección aleatoria.
            String direccion = "Calle " + (r.nextInt(100) + 1);

            // Generamos un código postal de 5 dígitos.
            String cp = String.format("%05d", r.nextInt(100000));

            // Seleccionamos una provincia aleatoria.
            String provincia = provincias[r.nextInt(provincias.length)];

            // Establecemos España como país.
            String pais = "España";

            // Montamos la línea con los 10 campos separados por punto y coma.
            datos[i] = id + ";" +
                    nombre + ";" +
                    apellido1 + " " + apellido2 + ";" +
                    edad + ";" +
                    telefono + ";" +
                    email + ";" +
                    direccion + ";" +
                    cp + ";" +
                    provincia + ";" +
                    pais;
        }

        // Mostramos los datos generados.
        for (String dato : datos) {
            System.out.println(dato);
        }

        // Escribimos los datos en el fichero CSV.
        generarFichero("alumnos.csv");
    }

    // Método para escribir los datos en el fichero.
    public static void generarFichero(String nombreFichero) {

        // Comprobamos que existan datos para guardar.
        if (datos == null || datos.length == 0) {
            System.out.println("ERROR: No hay datos para guardar.");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreFichero))) {

            // Escribimos cada alumno en una línea diferente.
            for (String dato : datos) {
                bw.write(dato);
                bw.newLine();
            }

            System.out.println("\n¡Se ha creado el fichero correctamente!");

        } catch (IOException e) {
            System.out.println("ERROR al generar el fichero: " + e.getMessage());
        }
    }
}