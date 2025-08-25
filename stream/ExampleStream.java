package com.cincout.proyecto.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * Ejemplo del uso de la API {@link Stream} en Java.
 *
 * <h2>¿Qué es un Stream?</h2>
 * <p>
 * Un {@link Stream} representa una secuencia de datos que permite realizar operaciones
 * de forma declarativa (similar a SQL) sobre colecciones, arrays o datos generados dinámicamente.
 * </p>
 *
 * <h2>Características principales:</h2>
 * <ul>
 *   <li>No almacena datos, sino que procesa los elementos de una fuente.</li>
 *   <li>Soporta operaciones intermedias (ej. {@code filter}, {@code map}).</li>
 *   <li>Finaliza con operaciones terminales (ej. {@code forEach}, {@code toList}).</li>
 *   <li>Permite procesamiento secuencial y paralelo.</li>
 * </ul>
 *
 * <h2>Este ejemplo muestra:</h2>
 * <ul>
 *   <li>Creación de Streams a partir de listas y arrays.</li>
 *   <li>Creación de Streams con {@code Stream.of} y {@code Stream.generate}.</li>
 *   <li>Uso de operaciones intermedias como {@code filter} y {@code map}.</li>
 *   <li>Uso de operaciones terminales como {@code forEach}.</li>
 * </ul>
 */
public class ExampleStream {

    /**
     * Método principal que demuestra diferentes formas de crear y usar {@link Stream}.
     *
     * @param args argumentos de consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {

        // ---------- Ejemplo 1: Stream desde una lista ----------
        List<Integer> numbers = List.of(1, 2, 3, 6, 8, 9);
        Stream<Integer> streamNumber = numbers.stream();

        // Operación terminal: imprime cada número
        streamNumber.forEach(System.out::println);

        // ---------- Ejemplo 2: Stream.of ----------
        Stream<String> stream = Stream.of("A", "B", "C");

        // Imprime cada elemento del Stream
        stream.forEach(System.out::println);

        // ---------- Ejemplo 3: Arrays.stream ----------
        String[] array = {"x", "y", "z"};
        Stream<String> stream2 = Arrays.stream(array);

        // Imprime los elementos del array
        stream2.forEach(System.out::println);

        // ---------- Ejemplo 4: Stream.generate ----------
        // Genera un Stream infinito de "Hola loco mundo!!" y se limita a 4 elementos
        Stream<String> holaStream = Stream.generate(() -> "Hola loco mundo!!").limit(4);

        holaStream.forEach(System.out::println);

        // ---------- Ejemplo 5: Operaciones intermedias (filter, map) ----------
        List<String> names = List.of("Anderson", "Ana");

        // Filtra nombres con longitud > 3, convierte a mayúsculas y los imprime
        names.stream()
                .filter(name -> name.length() > 3)   // Operación intermedia: filtro
                .map(String::toUpperCase)           // Operación intermedia: transformación
                .forEach(System.out::println);      // Operación terminal
    }
}
