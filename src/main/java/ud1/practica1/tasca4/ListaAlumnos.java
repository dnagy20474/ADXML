package ud1.practica1.tasca4;

import jakarta.xml.bind.annotation.*;
import java.util.*;

@XmlRootElement(name = "alumnos")
@XmlAccessorType(XmlAccessType.FIELD)

public class ListaAlumnos {

    // Lista que contiene todos los alumnos.
    @XmlElement(name = "alumno")
    private ArrayList<Alumno> alumnos;

    // Constructor vacío necesario para JAXB.
    public ListaAlumnos() {
        alumnos = new ArrayList<>();
    }

    // Constructor para recibir una lista de alumnos.
    public ListaAlumnos(ArrayList<Alumno> alumnos) {
        this.alumnos = alumnos;
    }

    // Getter y setter de la lista.
    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(ArrayList<Alumno> alumnos) {
        this.alumnos = alumnos;
    }
}