package main.java.com.ingenieros;

import java.util.ArrayDeque;
import java.util.Deque;

public class JefeProyecto {
    private String nombre;
    private Nivel nivel;
    private Especialidad especialidad;
    private Deque<Ingeniero> ingenieros;

    public JefeProyecto() {
        this.ingenieros = new ArrayDeque<>();
    }

    public JefeProyecto(String nombre, Nivel nivel, Especialidad especialidad) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.especialidad = especialidad;
        this.ingenieros = new ArrayDeque<>();
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNivel(Nivel nivel) { this.nivel = nivel; }
    public void setEspecialidad(Especialidad especialidad) { this.especialidad = especialidad; }

    public void agregarIngeniero(Ingeniero i) {
        ingenieros.add(i);
    }

    public Deque<Ingeniero> getIngenieros() {
        return ingenieros;
    }
}