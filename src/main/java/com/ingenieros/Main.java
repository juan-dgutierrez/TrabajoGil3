package main.java.com.ingenieros;

import java.util.*;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Stack<Ingeniero> ingenieros = new Stack<>();

        Ingeniero i1 = new Ingeniero("Ana", Nivel.JUNIOR, Especialidad.CIVIL);
        Ingeniero i2 = new Ingeniero("Carlos", Nivel.JUNIOR, Especialidad.MECANICO);
        Ingeniero i3 = new Ingeniero("Laura", Nivel.JUNIOR, Especialidad.SISTEMAS);
        Ingeniero i4 = new Ingeniero("Pedro", Nivel.JUNIOR, Especialidad.ELECTRICO);
        Ingeniero i5 = new Ingeniero("Sofia", Nivel.JUNIOR, Especialidad.INDUSTRIAL);

        for (int j = 1; j <= 5; j++) {
            i1.agregarProyecto(j);
            i2.agregarProyecto(j + 1);
            i3.agregarProyecto(j + 2);
            i4.agregarProyecto(j + 3);
            i5.agregarProyecto(j + 4);
        }

        ingenieros.push(i1);
        ingenieros.push(i2);
        ingenieros.push(i3);
        ingenieros.push(i4);
        ingenieros.push(i5);

        JefeProyecto jefe = new JefeProyecto("Ingeniero Jefe", Nivel.EXPERTO, Especialidad.SISTEMAS);
        for (Ingeniero i : ingenieros) {
            jefe.agregarIngeniero(i);
        }

        System.out.println("\n--- Ingenieros con ListIterator ---");
        ListIterator<Ingeniero> listIterator = ingenieros.listIterator();
        while (listIterator.hasNext()) {
            Ingeniero i = listIterator.next();
            System.out.println(i.getNombre() + " - " + i.getNivel() + " - " + i.getEspecialidad());
        }

        System.out.println("\n--- Ingenieros con Iterator ---");
        Iterator<Ingeniero> iterator = jefe.getIngenieros().iterator();
        while (iterator.hasNext()) {
            Ingeniero i = iterator.next();
            System.out.println(i.getNombre() + " - " + i.getNivel() + " - " + i.getEspecialidad());
        }

        System.out.println("\n--- Ingenieros de SISTEMAS ---");
        Deque<Ingeniero> dequeIngenieros = new ArrayDeque<>(ingenieros);
        dequeIngenieros.stream().filter(i -> i.getEspecialidad() == Especialidad.SISTEMAS).forEach(i -> System.out.println("Ingeniero de Sistemas: " + i.getNombre()));

        Function<Ingeniero, Integer> totalProyectos = i -> i.getProyectos().stream().mapToInt(Integer::intValue).sum();

        System.out.println("\n--- Total de proyectos ---");
        ingenieros.get(0).verTotalProyectos(totalProyectos);
    }
}
