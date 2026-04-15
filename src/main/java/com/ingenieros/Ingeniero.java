package main.java.com.ingenieros;

import java.util.Stack;
import java.util.function.Function;

public class Ingeniero {
    private String nombre;
    private Nivel nivel;
    private Especialidad especialidad;
    private Stack<Integer> proyectos;

    public Ingeniero() {
        this.proyectos = new Stack<>();
    }

    public Ingeniero(String nombre, Nivel nivel, Especialidad especialidad) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.especialidad = especialidad;
        this.proyectos = new Stack<>();
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNivel(Nivel nivel) { this.nivel = nivel; }
    public void setEspecialidad(Especialidad especialidad) { this.especialidad = especialidad; }

    public String getNombre() { return nombre; }
    public Nivel getNivel() { return nivel; }
    public Especialidad getEspecialidad() { return especialidad; }
    public Stack<Integer> getProyectos() { return proyectos; }

    public void agregarProyecto(int proyecto) {
        proyectos.push(proyecto);
    }

    public void verTotalProyectos(Function<Ingeniero, Integer> funcion) {
        int total = funcion.apply(this);
        System.out.println("Total de proyectos de " + nombre + ": " + total);
    }
}