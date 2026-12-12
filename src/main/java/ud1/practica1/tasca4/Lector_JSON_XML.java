package ud1.practica1.tasca4;

// Importamos las librerías necesarias para trabajar con JSON.
import com.fasterxml.jackson.core.type.*;
import com.fasterxml.jackson.databind.*;

// Importamos las librerías necesarias para trabajar con XML.
import jakarta.xml.bind.*;

// Importamos las clases necesarias de Java.
import java.io.*;
import java.util.*;

public class Lector_JSON_XML {

    // Scanner para leer los datos introducidos por el usuario.
    private final Scanner teclado = new Scanner(System.in);

    // Lista donde guardaremos los alumnos cargados desde el archivo.
    private ArrayList<Alumno> alumnos = new ArrayList<>();

    // Archivo que se ha cargado para poder guardar posteriormente los cambios.
    private File archivoActual;

    // Indica si el archivo cargado es JSON o XML.
    private String tipoArchivo = "";

    // Método que muestra el menú principal.
    public void menu() {

        // Variable para guardar la opción seleccionada.
        int opcion;

        do {
            System.out.println("\n------------------------------");
            System.out.println("       LECTOR JSON Y XML");
            System.out.println("------------------------------");
            System.out.println("1. Cargar archivo JSON o XML");
            System.out.println("2. Mostrar todos los alumnos");
            System.out.println("3. Mostrar número total de alumnos");
            System.out.println("4. Buscar alumno por ID");
            System.out.println("5. Eliminar alumno");
            System.out.println("6. Modificar alumno");
            System.out.println("7. Calcular media de edad");
            System.out.println("8. Salir");
            System.out.println("------------------------------");

            // Leemos la opción introducida por el usuario.
            opcion = leerEntero("Selecciona una opción: ");

            // Ejecutamos el método correspondiente a la opción.
            switch (opcion) {
                case 1:
                    cargarArchivo();
                    break;

                case 2:
                    mostrarAlumnos();
                    break;

                case 3:
                    mostrarTotalAlumnos();
                    break;

                case 4:
                    buscarAlumno();
                    break;

                case 5:
                    eliminarAlumno();
                    break;

                case 6:
                    modificarAlumno();
                    break;

                case 7:
                    calcularMediaEdad();
                    break;

                case 8:
                    System.out.println("\nSaliendo del programa...");
                    break;

                default:
                    System.out.println("\nERROR: Selecciona una opción del 1 al 8.");
            }

        } while (opcion != 8);
    }

    // Método que solicita un número entero y controla los posibles errores.
    private int leerEntero(String mensaje) {

        int numero;

        while (true) {
            System.out.print(mensaje);

            try {
                numero = Integer.parseInt(teclado.nextLine().trim());
                return numero;

            } catch (NumberFormatException e) {
                System.out.println("ERROR: Debes introducir un número entero.");
            }
        }
    }

    // Método que comprueba si ya se ha cargado algún archivo.
    private boolean comprobarCarga() {
        if (archivoActual == null || alumnos.isEmpty()) {
            System.out.println("\nERROR: Primero debes cargar un archivo con alumnos.");
            return false;
        }

        return true;
    }

    // Método que solicita la ruta del archivo y detecta su formato.
    private void cargarArchivo() {
        System.out.println("\n--- CARGAR ARCHIVO ---");

        System.out.print("Introduce la ruta del archivo JSON o XML: ");
        String ruta = teclado.nextLine().trim();

        // Comprobamos que la ruta no esté vacía.
        if (ruta.isEmpty()) {
            System.out.println("ERROR: La ruta no puede estar vacía.");
            return;
        }

        File archivo = new File(ruta);

        // Comprobamos que el archivo exista y sea un archivo normal.
        if (!archivo.exists() || !archivo.isFile()) {
            System.out.println("ERROR: No se ha encontrado el archivo indicado.");
            return;
        }

        // Obtenemos el nombre del archivo en minúsculas para comprobar su extensión.
        String nombreArchivo = archivo.getName().toLowerCase();

        String formatoCargado = "";

        try {
            ArrayList<Alumno> alumnosCargados;

            // Si el archivo termina en .json, utilizamos Jackson.
            if (nombreArchivo.endsWith(".json")) {

                ObjectMapper mapper = new ObjectMapper();

                // Leemos el JSON y lo convertimos en una lista de alumnos.
                alumnosCargados = mapper.readValue(
                        archivo,
                        new TypeReference<ArrayList<Alumno>>() {}
                );

                formatoCargado = "JSON";

                // Si el archivo termina en .xml, utilizamos JAXB.
            } else if (nombreArchivo.endsWith(".xml")) {

                JAXBContext contexto = JAXBContext.newInstance(ListaAlumnos.class);

                Unmarshaller unmarshaller = contexto.createUnmarshaller();

                // Leemos el XML y recuperamos el objeto ListaAlumnos.
                ListaAlumnos lista = (ListaAlumnos) unmarshaller.unmarshal(archivo);

                alumnosCargados = lista.getAlumnos();

                formatoCargado = "XML";

            } else {
                System.out.println("ERROR: El archivo debe tener extensión .json o .xml.");
                return;
            }

            // Comprobamos que la lista obtenida no sea nula.
            if (alumnosCargados == null || alumnosCargados.isEmpty()) {
                System.out.println("ERROR: El archivo no contiene alumnos.");
                return;
            }

            // Comprobamos que no haya alumnos nulos ni IDs incorrectos o repetidos.
            if (!validarAlumnos(alumnosCargados)) {
                System.out.println("ERROR: El archivo contiene alumnos o IDs no válidos.");
                return;
            }

            // Guardamos la lista y el archivo que se han cargado correctamente.
            alumnos = alumnosCargados;
            archivoActual = archivo;
            tipoArchivo = formatoCargado;

            System.out.println("\n¡Archivo cargado correctamente!");
            System.out.println("Formato: " + tipoArchivo);
            System.out.println("Número de alumnos cargados: " + alumnos.size());

        } catch (Exception e) {
            System.out.println("ERROR al cargar el archivo: " + e.getMessage());
        }
    }

    // Método que comprueba que los alumnos cargados tengan IDs válidos y no repetidos.
    private boolean validarAlumnos(ArrayList<Alumno> lista) {

        Set<Integer> ids = new HashSet<>();

        for (Alumno alumno : lista) {
            // Comprobamos que el objeto alumno no sea nulo.
            if (alumno == null) {
                return false;
            }

            // Comprobamos que el ID sea positivo y no esté repetido.
            if (alumno.getIdAlumno() <= 0 || !ids.add(alumno.getIdAlumno())) {
                return false;
            }

            // Comprobamos que la edad no sea negativa.
            if (alumno.getEdad() < 0) {
                return false;
            }
        }

        return true;
    }

    // Método que muestra todos los alumnos de la lista.
    private void mostrarAlumnos() {
        System.out.println("\n--- LISTA DE ALUMNOS ---");

        if (!comprobarCarga()) {
            return;
        }

        // Recorremos la lista y mostramos cada alumno.
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
    }

    // Método que muestra el número total de alumnos cargados.
    private void mostrarTotalAlumnos() {
        System.out.println("\n--- TOTAL DE ALUMNOS ---");

        if (!comprobarCarga()) {
            return;
        }

        System.out.println("Número total de alumnos: " + alumnos.size());
    }

    // Método que busca un alumno utilizando su ID.
    private void buscarAlumno() {
        System.out.println("\n--- BUSCAR ALUMNO ---");

        if (!comprobarCarga()) {
            return;
        }

        int id = leerEntero("Introduce el ID del alumno que quieres buscar: ");

        // Recorremos la lista para encontrar el ID indicado.
        for (Alumno alumno : alumnos) {
            if (alumno.getIdAlumno() == id) {
                System.out.println("\nAlumno encontrado:");
                System.out.println(alumno);
                return;
            }
        }

        System.out.println("No se ha encontrado ningún alumno con ese ID.");
    }

    // Método que elimina un alumno de la lista.
    private void eliminarAlumno() {
        System.out.println("\n--- ELIMINAR ALUMNO ---");

        if (!comprobarCarga()) {
            return;
        }

        int id = leerEntero("Introduce el ID del alumno que quieres eliminar: ");

        // Buscamos la posición del alumno dentro de la lista.
        for (int i = 0; i < alumnos.size(); i++) {

            Alumno alumno = alumnos.get(i);

            if (alumno.getIdAlumno() == id) {
                System.out.println("\nAlumno encontrado:");
                System.out.println(alumno);

                System.out.print("¿Estás seguro de que quieres eliminarlo? (S/N): ");
                String respuesta = teclado.nextLine().trim();

                if (respuesta.equalsIgnoreCase("S")) {
                    // Eliminamos el alumno y guardamos los cambios en el archivo.
                    alumnos.remove(i);

                    if (guardarCambios()) {
                        System.out.println("¡Alumno eliminado correctamente!");
                    } else {
                        // Si no se puede guardar, recuperamos el alumno eliminado.
                        alumnos.add(i, alumno);
                        System.out.println("No se han podido guardar los cambios. El alumno se ha recuperado.");
                    }

                } else {
                    System.out.println("Operación cancelada.");
                }

                return;
            }
        }

        System.out.println("No se ha encontrado ningún alumno con ese ID.");
    }

    // Método que modifica los datos de un alumno.
    private void modificarAlumno() {
        System.out.println("\n--- MODIFICAR ALUMNO ---");

        if (!comprobarCarga()) {
            return;
        }

        int id = leerEntero("Introduce el ID del alumno que quieres modificar: ");

        // Buscamos el alumno que queremos modificar.
        for (int i = 0; i < alumnos.size(); i++) {

            Alumno alumno = alumnos.get(i);

            if (alumno.getIdAlumno() == id) {
                System.out.println("\nAlumno encontrado:");
                System.out.println(alumno);

                System.out.println("\nIntroduce los nuevos datos del alumno:");

                // Solicitamos los nuevos datos.
                int nuevoId;

                while (true) {
                    nuevoId = leerEntero("Nuevo ID: ");

                    // Comprobamos que el ID sea positivo y no pertenezca a otro alumno.
                    if (nuevoId <= 0) {
                        System.out.println("ERROR: El ID debe ser positivo.");
                    } else if (existeId(nuevoId) && nuevoId != id) {
                        System.out.println("ERROR: Ese ID ya pertenece a otro alumno.");
                    } else {
                        break;
                    }
                }

                String nombre = pedirTexto("Nuevo nombre: ");
                String apellido = pedirTexto("Nuevo apellido: ");

                int edad;

                do {
                    edad = leerEntero("Nueva edad: ");

                    if (edad < 0) {
                        System.out.println("ERROR: La edad no puede ser negativa.");
                    }

                } while (edad < 0);
                String telefono = pedirTexto("Nuevo teléfono: ");
                String email = pedirTexto("Nuevo email: ");
                String direccion = pedirTexto("Nueva dirección: ");
                String cp = pedirTexto("Nuevo código postal: ");
                String provincia = pedirTexto("Nueva provincia: ");
                String pais = pedirTexto("Nuevo país: ");

                // Creamos un objeto con los nuevos datos.
                Alumno alumnoModificado = new Alumno(
                        nuevoId,
                        nombre,
                        apellido,
                        edad,
                        telefono,
                        email,
                        direccion,
                        cp,
                        provincia,
                        pais
                );

                // Sustituimos el alumno antiguo por el nuevo.
                alumnos.set(i, alumnoModificado);

                // Guardamos los cambios en el archivo original.
                if (guardarCambios()) {
                    System.out.println("\n¡Alumno modificado correctamente!");
                    System.out.println(alumnoModificado);
                } else {
                    // Si falla el guardado, recuperamos los datos anteriores.
                    alumnos.set(i, alumno);
                    System.out.println("No se han podido guardar los cambios. Se han recuperado los datos anteriores.");
                }

                return;
            }
        }

        System.out.println("No se ha encontrado ningún alumno con ese ID.");
    }

    // Método que solicita un texto y comprueba que no esté vacío.
    private String pedirTexto(String mensaje) {

        String texto;

        do {
            System.out.print(mensaje);
            texto = teclado.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("ERROR: Este campo no puede estar vacío.");
            }

        } while (texto.isEmpty());

        return texto;
    }

    // Método que comprueba si un ID ya existe en la lista.
    private boolean existeId(int id) {
        for (Alumno alumno : alumnos) {
            if (alumno.getIdAlumno() == id) {
                return true;
            }
        }

        return false;
    }

    // Método que calcula la media de edad de todos los alumnos.
    private void calcularMediaEdad() {
        System.out.println("\n--- MEDIA DE EDAD ---");

        if (!comprobarCarga()) {
            return;
        }

        int sumaEdades = 0;

        // Sumamos las edades de todos los alumnos.
        for (Alumno alumno : alumnos) {
            sumaEdades += alumno.getEdad();
        }

        // Calculamos la media dividiendo entre el número de alumnos.
        double media = (double) sumaEdades / alumnos.size();

        System.out.printf("La media de edad de los alumnos es: %.2f años%n", media);
    }

    // Método que guarda los cambios realizados en el archivo original.
    private boolean guardarCambios() {
        try {

            // Si el archivo original era JSON, volvemos a generarlo con Jackson.
            if (tipoArchivo.equals("JSON")) {

                ObjectMapper mapper = new ObjectMapper();

                // Guardamos la lista con formato ordenado.
                mapper.writerWithDefaultPrettyPrinter().writeValue(archivoActual, alumnos);

                // Si el archivo original era XML, lo generamos de nuevo con JAXB.
            } else if (tipoArchivo.equals("XML")) {
                JAXBContext contexto = JAXBContext.newInstance(ListaAlumnos.class);

                Marshaller marshaller = contexto.createMarshaller();

                // Activamos el formato ordenado del XML.
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

                // Establecemos la codificación UTF-8.
                marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");

                // Creamos el objeto contenedor con la lista actualizada.
                ListaAlumnos lista = new ListaAlumnos(alumnos);

                // Guardamos el XML actualizado en el archivo original.
                marshaller.marshal(lista, archivoActual);

            } else {
                System.out.println("ERROR: No se reconoce el formato del archivo.");
                return false;
            }

            return true;

        } catch (Exception e) {
            System.out.println("ERROR al guardar los cambios: " + e.getMessage());
            return false;
        }
    }
}