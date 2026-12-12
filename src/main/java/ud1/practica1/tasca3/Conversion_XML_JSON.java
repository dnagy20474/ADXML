package ud1.practica1.tasca3;

import com.fasterxml.jackson.databind.*;
import jakarta.xml.bind.*;
import java.io.*;
import java.util.*;

public class Conversion_XML_JSON {

    // Scanner para leer los datos introducidos por el usuario.
    private Scanner teclado = new Scanner(System.in);

    // ArrayList donde guardaremos los alumnos leídos del CSV.
    private ArrayList<Alumno> alumnos = new ArrayList<>();

    // Método para mostrar el menú principal.
    public void menu() {

        int opcion;

        do {
            System.out.println("\n--------------------------------");
            System.out.println("      CONVERSIÓN JSON / XML");
            System.out.println("--------------------------------\n");

            System.out.println("1. Convertir archivo CSV a JSON.");
            System.out.println("2. Convertir archivo CSV a XML.");
            System.out.println("0. Salir.\n");

            // Pedimos al usuario que seleccione una opción.
            opcion = leerEntero("Selecciona una opción: ");

            switch (opcion) {
                case 1:
                    // Realizamos la conversión a JSON.
                    convertirJSON();
                    break;

                case 2:
                    // Realizamos la conversión a XML.
                    convertirXML();
                    break;

                case 0:
                    System.out.println("¡Hasta pronto!");
                    break;

                default:
                    System.out.println("ERROR: Selecciona una opción del 0 al 2.");
                    break;
            }
        } while (opcion != 0);
    }

    // Método auxiliar para leer números enteros.
    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            // Comprobamos que exista una línea para leer.
            if (!teclado.hasNextLine()) {
                return 0;
            }

            String entrada = teclado.nextLine().trim();

            try {
                // Convertimos el texto introducido a entero.
                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {
                System.out.println("ERROR: Introduce un número entero.");
            }
        }
    }

    // Método para pedir la ruta del archivo CSV.
    private String pedirRuta() {
        System.out.print("\nIntroduce la ruta del archivo CSV: ");

        // Leemos la ruta completa.
        return teclado.nextLine().trim();
    }

    // Método para leer el archivo CSV y cargar los alumnos.
    private boolean cargarCSV(String ruta) {
        // Limpiamos la lista antes de cargar los datos.
        alumnos.clear();

        // Contador para controlar las líneas del archivo.
        int numeroLinea = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            // Leemos el archivo línea por línea.
            while ((linea = br.readLine()) != null) {

                numeroLinea++;

                // Separamos los campos utilizando el punto y coma.
                String[] datos = linea.split(";", -1);

                // Comprobamos que la línea tenga los 10 campos.
                if (datos.length != 10) {
                    System.out.println("ERROR en la línea " + numeroLinea +
                            ": debe contener 10 campos.");

                    continue;
                }

                try {
                    // Convertimos los campos numéricos.
                    int id = Integer.parseInt(datos[0].trim());
                    int edad = Integer.parseInt(datos[3].trim());

                    // Comprobamos que el ID sea positivo.
                    if (id <= 0) {
                        System.out.println("ERROR en la línea " + numeroLinea +
                                ": el ID debe ser positivo.");

                        continue;
                    }

                    // Comprobamos que no exista otro alumno con el mismo ID.
                    boolean idRepetido = false;

                    for (Alumno alumno : alumnos) {
                        if (alumno.getIdAlumno() == id) {
                            idRepetido = true;
                            break;
                        }
                    }

                    if (idRepetido) {
                        System.out.println("ERROR en la línea " + numeroLinea +
                                ": el ID está repetido.");

                        continue;
                    }

                    // Creamos un nuevo alumno con los datos del CSV.
                    Alumno nuevoAlumno = new Alumno(
                            id,
                            datos[1].trim(),
                            datos[2].trim(),
                            edad,
                            datos[4].trim(),
                            datos[5].trim(),
                            datos[6].trim(),
                            datos[7].trim(),
                            datos[8].trim(),
                            datos[9].trim()
                    );

                    // Añadimos el alumno al ArrayList.
                    alumnos.add(nuevoAlumno);

                } catch (NumberFormatException e) {
                    // Mostramos un error si el ID o la edad no son números.
                    System.out.println("ERROR en la línea " + numeroLinea +
                            ": el ID o la edad no son válidos.");
                }
            }

            // Comprobamos que se hayan cargado alumnos.
            if (alumnos.isEmpty()) {
                System.out.println("ERROR: No se han encontrado alumnos válidos.");
                return false;
            }

            System.out.println("\n¡CSV leído correctamente!");
            System.out.println("Número de alumnos cargados: " + alumnos.size());

            return true;

        } catch (IOException e) {
            System.out.println("ERROR al leer el fichero CSV: " + e.getMessage());
            return false;
        }
    }

    // Método para convertir el CSV a JSON utilizando Jackson.
    public void convertirJSON() {
        System.out.println("\n--- CONVERSIÓN A JSON ---");

        // Pedimos la ruta del archivo CSV.
        String ruta = pedirRuta();

        // Comprobamos que la ruta no esté vacía.
        if (ruta.isEmpty()) {
            System.out.println("ERROR: La ruta no puede estar vacía.");
            return;
        }

        // Leemos los alumnos del CSV.
        if (!cargarCSV(ruta)) {
            return;
        }

        try {
            // Creamos el objeto encargado de convertir a JSON.
            ObjectMapper mapper = new ObjectMapper();

            // Indicamos que queremos un JSON ordenado y fácil de leer.
            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            // Creamos el archivo de salida en la misma carpeta que el CSV.
            File ficheroCSV = new File(ruta);
            File ficheroJSON = new File(ficheroCSV.getAbsoluteFile().getParent(),
                    "alumnos.json");

            // Convertimos el ArrayList a formato JSON y lo guardamos.
            mapper.writeValue(ficheroJSON, alumnos);

            System.out.println("\n¡Conversión a JSON realizada correctamente!");
            System.out.println("Archivo generado: " + ficheroJSON.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("ERROR al generar el archivo JSON: " + e.getMessage());
        }
    }

    // Método para convertir el CSV a XML utilizando JAXB.
    public void convertirXML() {
        System.out.println("\n--- CONVERSIÓN A XML ---");

        // Pedimos la ruta del archivo CSV.
        String ruta = pedirRuta();

        // Comprobamos que la ruta no esté vacía.
        if (ruta.isEmpty()) {
            System.out.println("ERROR: La ruta no puede estar vacía.");
            return;
        }

        // Leemos los alumnos del CSV.
        if (!cargarCSV(ruta)) {
            return;
        }

        try {
            // Creamos un objeto que contiene la lista de alumnos.
            ListaAlumnos listaAlumnos = new ListaAlumnos(alumnos);

            // Creamos el contexto JAXB para la clase ListaAlumnos.
            JAXBContext contexto = JAXBContext.newInstance(ListaAlumnos.class);

            // Creamos el objeto encargado de generar el XML.
            Marshaller marshaller = contexto.createMarshaller();

            // Indicamos que queremos que el XML esté bien organizado.
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            // Indicamos que el documento utilizará UTF-8.
            marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");

            // Creamos el archivo XML en la misma carpeta que el CSV.
            File ficheroCSV = new File(ruta);
            File ficheroXML = new File(ficheroCSV.getAbsoluteFile().getParent(),
                    "alumnos.xml");

            // Convertimos el objeto a XML y lo guardamos.
            marshaller.marshal(listaAlumnos, ficheroXML);

            System.out.println("\n¡Conversión a XML realizada correctamente!");
            System.out.println("Archivo generado: " + ficheroXML.getAbsolutePath());

        } catch (Exception e) {
            System.out.println("ERROR al generar el archivo XML: " + e.getMessage());
        }
    }
}