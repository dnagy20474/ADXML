package ud1.practica1.tasca2;

import java.io.*;
import java.time.*;
import java.time.format.*;
import java.util.*;

public class LeerCSV {

    // Scanner para leer los datos que introduce el usuario.
    private Scanner teclado = new Scanner(System.in);

    // ArrayList donde guardaremos los alumnos.
    private ArrayList<Alumno> alumnos = new ArrayList<>();

    // Nombre del fichero principal.
    private final String NOMBRE_FICHERO = "alumnos.csv";

    // Constructor: cargamos los alumnos al iniciar el programa.
    public LeerCSV() {
        cargarFichero(NOMBRE_FICHERO);
    }

    // Método auxiliar para leer números enteros.
    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            // Comprobamos que todavía haya datos para leer.
            if (!teclado.hasNextLine()) {
                return -1;
            }

            String entrada = teclado.nextLine().trim();

            try {
                // Intentamos convertir el texto a entero.
                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {
                System.out.println("ERROR: Tiene que introducir un número entero.");
            }
        }
    }

    // Método auxiliar para leer textos obligatorios.
    private String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            if (!teclado.hasNextLine()) {
                return null;
            }

            String texto = teclado.nextLine().trim();

            // Comprobamos que el texto no esté vacío.
            if (texto.isEmpty()) {
                System.out.println("ERROR: Este campo no puede estar vacío.");
            } else if (texto.contains(";")) {
                // Evitamos que el punto y coma rompa la estructura del CSV.
                System.out.println("ERROR: No se puede introducir el carácter ;");
            } else {
                return texto;
            }
        }
    }

    // Método para mostrar el menú principal.
    public void menu() {

        int opcion;

        do {
            System.out.println("\n----------------");
            System.out.println("      Menú      ");
            System.out.println("----------------\n");

            System.out.println("1. Cargar los datos del CSV.");
            System.out.println("2. Añadir alumno.");
            System.out.println("3. Buscar alumno a partir de su ID.");
            System.out.println("4. Eliminar alumno a partir de su ID.");
            System.out.println("5. Modificar un alumno a partir de su ID.");
            System.out.println("6. Contar alumnos.");
            System.out.println("7. Generar un nuevo archivo alumnos-[fecha-hora].csv");
            System.out.println("0. Salir.\n");

            // Pedimos una opción al usuario.
            opcion = leerEntero("Selecciona una opción del menú: ");

            // Si no hay más datos de entrada, salimos del menú.
            if (opcion == -1) {
                opcion = 0;
            }

            // Comprobamos que la opción esté entre 0 y 7.
            if (opcion < 0 || opcion > 7) {
                System.out.println("ERROR: Introduce un número del 0 al 7.");

            } else {
                // Ejecutamos el método correspondiente a la opción elegida.
                switch (opcion) {
                    case 1:
                        cargarFichero(NOMBRE_FICHERO);
                        break;

                    case 2:
                        anyadirAlumno();
                        break;

                    case 3:
                        buscarAlumno();
                        break;

                    case 4:
                        eliminarAlumno();
                        break;

                    case 5:
                        modificarAlumno();
                        break;

                    case 6:
                        System.out.println("\nNúmero de alumnos: " + alumnos.size());
                        break;

                    case 7:
                        generarNuevoFichero();
                        break;

                    case 0:
                        System.out.println("¡Hasta pronto!");
                        break;
                }
            }
        } while (opcion != 0);
    }

    // Método para añadir un alumno al ArrayList.
    public void anyadirAlumno() {
        System.out.println("\n--- AÑADIR ALUMNO ---");

        // Pedimos el ID del alumno.
        int id = leerEntero("Introduce el ID del alumno: ");

        if (id <= 0) {
            System.out.println("ERROR: El ID debe ser un número positivo.");
            return;
        }

        // Comprobamos que no exista otro alumno con el mismo ID.
        if (buscarIndicePorID(id) != -1) {
            System.out.println("ERROR: Ya existe un alumno con ese ID.");
            return;
        }

        // Pedimos el resto de datos.
        String nombre = leerTexto("Introduce el nombre: ");
        if (nombre == null) return;

        String apellido = leerTexto("Introduce el apellido: ");
        if (apellido == null) return;

        int edad = leerEntero("Introduce la edad: ");

        if (edad < 0) {
            System.out.println("ERROR: La edad debe ser un número positivo.");
            return;
        }

        String telefono = leerTexto("Introduce el teléfono: ");
        if (telefono == null) return;

        // Comprobamos que el teléfono tenga 9 dígitos.
        if (!telefono.matches("[0-9]{9}")) {
            System.out.println("ERROR: El teléfono debe tener 9 dígitos.");
            return;
        }

        String email = leerTexto("Introduce el email: ");
        if (email == null) return;

        // Comprobación sencilla del formato del correo.
        if (!email.matches(".+@.+\\..+")) {
            System.out.println("ERROR: El formato del email no es válido.");
            return;
        }

        String direccion = leerTexto("Introduce la dirección: ");
        if (direccion == null) return;

        String cp = leerTexto("Introduce el código postal: ");
        if (cp == null) return;

        // Comprobamos que el código postal tenga 5 dígitos.
        if (!cp.matches("[0-9]{5}")) {
            System.out.println("ERROR: El código postal debe tener 5 dígitos.");
            return;
        }

        String provincia = leerTexto("Introduce la provincia: ");
        if (provincia == null) return;

        String pais = leerTexto("Introduce el país: ");
        if (pais == null) return;

        // Creamos un objeto nuevo con los datos introducidos.
        Alumno nuevoAlumno = new Alumno(
                id, nombre, apellido, edad, telefono,
                email, direccion, cp, provincia, pais
        );

        // Añadimos el alumno al ArrayList.
        alumnos.add(nuevoAlumno);

        // Guardamos los cambios en el fichero principal.
        if (guardarFichero(NOMBRE_FICHERO)) {
            System.out.println("\n¡El alumno se ha añadido correctamente!");

        } else {
            // Si no se puede guardar, deshacemos el cambio en memoria.
            alumnos.remove(nuevoAlumno);

            System.out.println("ERROR: No se ha podido guardar el alumno.");
        }
    }

    // Método para buscar un alumno por su ID.
    public void buscarAlumno() {
        System.out.println("\n--- BUSCAR ALUMNO ---");

        int id = comprobarID();

        if (id == -1) {
            return;
        }

        // Buscamos la posición del alumno dentro del ArrayList.
        int posicion = buscarIndicePorID(id);

        if (posicion != -1) {
            // Obtenemos el alumno encontrado.
            Alumno alumno = alumnos.get(posicion);

            System.out.println("\nAlumno encontrado:");
            System.out.println("--------------------");
            System.out.println(alumno);

        } else {
            System.out.println("ERROR: No se ha encontrado ningún alumno con ese ID.");
        }
    }

    // Método para cargar los alumnos desde el fichero CSV.
    public void cargarFichero(String nombreFichero) {
        // Lista temporal para cargar los datos sin perder los anteriores
        // si ocurre algún problema durante la lectura.
        ArrayList<Alumno> alumnosCargados = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {

            String linea;

            // Leemos el fichero línea por línea.
            while ((linea = br.readLine()) != null) {
                // Separamos los campos utilizando el punto y coma.
                String[] datos = linea.split(";", -1);

                // Comprobamos que existan exactamente 10 campos.
                if (datos.length != 10) {
                    System.out.println("ERROR: Una línea del CSV no tiene 10 campos.");
                    continue;
                }

                try {
                    // Convertimos los campos numéricos.
                    int id = Integer.parseInt(datos[0].trim());
                    int edad = Integer.parseInt(datos[3].trim());

                    // Comprobamos que el ID sea positivo.
                    if (id <= 0) {
                        System.out.println("ERROR: Se ha encontrado un ID no válido.");
                        continue;
                    }

                    // Comprobamos que no haya IDs repetidos.
                    boolean idRepetido = false;

                    for (Alumno alumno : alumnosCargados) {
                        if (alumno.getIdAlumno() == id) {
                            idRepetido = true;
                            break;
                        }
                    }

                    if (idRepetido) {
                        System.out.println("ERROR: El ID " + id + " está repetido.");
                        continue;
                    }

                    // Creamos el objeto con los 10 campos del CSV.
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

                    // Añadimos el alumno a la lista temporal.
                    alumnosCargados.add(nuevoAlumno);

                } catch (NumberFormatException e) {
                    System.out.println("ERROR: El ID o la edad de un alumno no son válidos.");
                }
            }

            // Sustituimos la lista actual por los alumnos que hemos leído.
            alumnos.clear();
            alumnos.addAll(alumnosCargados);

            System.out.println("\n¡Se han leído los datos correctamente!");
            System.out.printf("Número de alumnos cargados: %d%n%n", alumnos.size());

        } catch (FileNotFoundException e) {
            System.out.println("ERROR: No se encuentra el fichero " + nombreFichero);

        } catch (IOException e) {
            System.out.println("ERROR de lectura: " + e.getMessage());
        }
    }

    // Método para eliminar un alumno a partir de su ID.
    public void eliminarAlumno() {
        System.out.println("\n--- ELIMINAR ALUMNO ---");

        int id = comprobarID();

        if (id == -1) {
            return;
        }

        // Buscamos la posición del alumno.
        int posicion = buscarIndicePorID(id);

        if (posicion == -1) {
            System.out.println("ERROR: No se ha encontrado ningún alumno con ese ID.");
            return;
        }

        // Guardamos el alumno antes de eliminarlo.
        Alumno alumnoEliminado = alumnos.get(posicion);

        // Eliminamos el alumno de la lista.
        alumnos.remove(posicion);

        // Guardamos los cambios en el CSV.
        if (guardarFichero(NOMBRE_FICHERO)) {
            System.out.println("\n¡El alumno se ha eliminado correctamente!");

        } else {
            // Si falla el guardado, recuperamos el alumno en su posición.
            alumnos.add(posicion, alumnoEliminado);

            System.out.println("ERROR: No se ha podido guardar el cambio. El alumno no se ha eliminado.");
        }
    }

    // Método para modificar los datos de un alumno.
    public void modificarAlumno() {
        System.out.println("\n--- MODIFICAR ALUMNO ---");

        int id = comprobarID();

        if (id == -1) {
            return;
        }

        // Buscamos la posición del alumno.
        int posicion = buscarIndicePorID(id);

        if (posicion == -1) {
            System.out.println("ERROR: No se ha encontrado ningún alumno con ese ID.");
            return;
        }

        // Obtenemos el alumno que queremos modificar.
        Alumno alumnoAntiguo = alumnos.get(posicion);

        System.out.println("\n¿Qué dato quieres modificar?");
        System.out.println("1. Nombre.");
        System.out.println("2. Apellido.");
        System.out.println("3. Edad.");
        System.out.println("4. Teléfono.");
        System.out.println("5. Email.");
        System.out.println("6. Dirección.");
        System.out.println("7. Código postal.");
        System.out.println("8. Provincia.");
        System.out.println("9. País.");

        int opcion = leerEntero("Selecciona el dato que quieres modificar: ");

        // Creamos un nuevo objeto copiando los datos actuales.
        Alumno alumnoModificado = new Alumno(
                alumnoAntiguo.getIdAlumno(),
                alumnoAntiguo.getNombre(),
                alumnoAntiguo.getApellido(),
                alumnoAntiguo.getEdad(),
                alumnoAntiguo.getTelefono(),
                alumnoAntiguo.getEmail(),
                alumnoAntiguo.getDireccion(),
                alumnoAntiguo.getCp(),
                alumnoAntiguo.getProvincia(),
                alumnoAntiguo.getPais()
        );

        // Modificamos solamente el campo seleccionado.
        switch (opcion) {
            case 1:
                String nombre = leerTexto("Introduce el nuevo nombre: ");
                if (nombre == null) return;
                alumnoModificado.setNombre(nombre);
                break;

            case 2:
                String apellido = leerTexto("Introduce el nuevo apellido: ");
                if (apellido == null) return;
                alumnoModificado.setApellido(apellido);
                break;

            case 3:
                int edad = leerEntero("Introduce la nueva edad: ");
                if (edad < 0) {
                    System.out.println("ERROR: La edad no puede ser negativa.");
                    return;
                }
                alumnoModificado.setEdad(edad);
                break;

            case 4:
                String telefono = leerTexto("Introduce el nuevo teléfono: ");
                if (telefono == null) return;

                if (!telefono.matches("[0-9]{9}")) {
                    System.out.println("ERROR: El teléfono debe tener 9 dígitos.");
                    return;
                }

                alumnoModificado.setTelefono(telefono);
                break;

            case 5:
                String email = leerTexto("Introduce el nuevo email: ");
                if (email == null) return;

                if (!email.matches(".+@.+\\..+")) {
                    System.out.println("ERROR: El formato del email no es válido.");
                    return;
                }

                alumnoModificado.setEmail(email);
                break;

            case 6:
                String direccion = leerTexto("Introduce la nueva dirección: ");
                if (direccion == null) return;
                alumnoModificado.setDireccion(direccion);
                break;

            case 7:
                String cp = leerTexto("Introduce el nuevo código postal: ");
                if (cp == null) return;

                if (!cp.matches("[0-9]{5}")) {
                    System.out.println("ERROR: El código postal debe tener 5 dígitos.");
                    return;
                }

                alumnoModificado.setCp(cp);
                break;

            case 8:
                String provincia = leerTexto("Introduce la nueva provincia: ");
                if (provincia == null) return;
                alumnoModificado.setProvincia(provincia);
                break;

            case 9:
                String pais = leerTexto("Introduce el nuevo país: ");
                if (pais == null) return;
                alumnoModificado.setPais(pais);
                break;

            default:
                System.out.println("ERROR: Selecciona una opción del 1 al 9.");
                return;
        }

        // Sustituimos el alumno antiguo por el nuevo.
        alumnos.set(posicion, alumnoModificado);

        // Guardamos los cambios en el fichero.
        if (guardarFichero(NOMBRE_FICHERO)) {
            System.out.println("\n¡El alumno se ha modificado correctamente!");

        } else {
            // Si falla el guardado, recuperamos el objeto anterior.
            alumnos.set(posicion, alumnoAntiguo);

            System.out.println("ERROR: No se ha podido guardar el cambio.");
        }
    }

    // Método para comprobar que el ID introducido sea correcto.
    public int comprobarID() {

        int id = leerEntero("Introduce el ID del alumno: ");

        // Comprobamos que el ID sea positivo.
        while (id != -1 && id <= 0) {
            System.out.println("ERROR: El ID debe ser un número positivo.");
            id = leerEntero("Introduce el ID del alumno: ");
        }

        return id;
    }

    // Método auxiliar para buscar la posición de un alumno por su ID.
    // Devuelve -1 si no encuentra ningún alumno.
    private int buscarIndicePorID(int id) {
        for (int i = 0; i < alumnos.size(); i++) {
            if (alumnos.get(i).getIdAlumno() == id) {
                return i;
            }
        }

        return -1;
    }

    // Método para guardar todos los alumnos en un fichero CSV.
    private boolean guardarFichero(String nombreFichero) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreFichero))) {
            // Recorremos el ArrayList para guardar todos los alumnos.
            for (Alumno alumno : alumnos) {

                // Montamos cada línea con los 10 campos separados por punto y coma.
                String linea = alumno.getIdAlumno() + ";" +
                        alumno.getNombre() + ";" +
                        alumno.getApellido() + ";" +
                        alumno.getEdad() + ";" +
                        alumno.getTelefono() + ";" +
                        alumno.getEmail() + ";" +
                        alumno.getDireccion() + ";" +
                        alumno.getCp() + ";" +
                        alumno.getProvincia() + ";" +
                        alumno.getPais();

                bw.write(linea);
                bw.newLine();
            }

            return true;

        } catch (IOException e) {
            System.out.println("ERROR al guardar el fichero: " + e.getMessage());
            return false;
        }
    }

    // Método para generar un nuevo fichero con la fecha y hora actual.
    public void generarNuevoFichero() {
        // Obtenemos la fecha y hora actual.
        LocalDateTime fechaHora = LocalDateTime.now();

        // Indicamos el formato que tendrá el nombre del fichero.
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

        // Convertimos la fecha y hora a texto.
        String fecha = fechaHora.format(formato);

        // Creamos el nombre del nuevo fichero.
        String nombreNuevoFichero = "alumnos-" + fecha + ".csv";

        // Guardamos los alumnos en el nuevo fichero.
        if (guardarFichero(nombreNuevoFichero)) {
            System.out.println("\n¡Se ha generado el nuevo fichero correctamente!");
            System.out.println("Nombre del fichero: " + nombreNuevoFichero);
        }
    }
}