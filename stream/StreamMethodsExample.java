package com.cincout.proyecto.stream;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Ejemplo práctico del uso de métodos de la API {@link java.util.stream.Stream}.
 *
 * <h2>Operaciones demostradas:</h2>
 * <ul>
 *   <li>{@code filter} → Filtra elementos según una condición.</li>
 *   <li>{@code map} → Transforma elementos.</li>
 *   <li>{@code flatMap} → Aplana estructuras anidadas.</li>
 *   <li>{@code distinct} → Elimina duplicados.</li>
 *   <li>{@code sorted} → Ordena elementos.</li>
 *   <li>{@code collect} → Recolecta resultados en {@link List} o {@link Set}.</li>
 *   <li>{@code count} → Cuenta los elementos.</li>
 *   <li>{@code reduce} → Combina valores en un único resultado (ej. suma).</li>
 *   <li>{@code forEach} → Itera e imprime los resultados.</li>
 * </ul>
 */
public class StreamMethodsExample {

    /**
     * Método principal que ejecuta ejemplos de operaciones sobre Streams.
     *
     * @param args argumentos de consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {

        // Lista de nombres con duplicados
        List<String> names = List.of("Anderson", "Ana", "Claudia", "Ana");

        // ---------- filter + toList ----------
        // Filtra nombres con longitud mayor a 3
        List<String> longNames = names.stream()
                .filter(n -> n.length() > 3)
                .toList();
        System.out.println("Nombres con longitud > 3: " + longNames);

        // ---------- map + collect ----------
        // Obtiene la longitud de cada nombre
        List<Integer> lengthNames = names.stream()
                .map(String::length)
                .collect(Collectors.toList());
        System.out.println("Longitudes de los nombres: " + lengthNames);

        // ---------- flatMap ----------
        // Aplana listas anidadas en una sola lista
        List<List<Integer>> list = List.of(List.of(1, 2, 3, 4), List.of(4, 3, 7, 8));
        List<Integer> flatNames = list.stream()
                .flatMap(Collection::stream)
                .toList();
        System.out.println("Lista aplanada: " + flatNames);

        // ---------- distinct + sorted ----------
        // Elimina duplicados y ordena los números
        List<Integer> numbers = List.of(1, 2, 3, 4, 4, 3);
        List<Integer> uniqueOrdered = numbers.stream()
                .distinct()
                .sorted()
                .toList();
        System.out.println("Números únicos y ordenados: " + uniqueOrdered);

        // ---------- collect to Set ----------
        // Convierte a Set (no permite duplicados)
        Set<String> setNames = names.stream()
                .filter(n -> n.length() > 2)
                .collect(Collectors.toSet());
        System.out.println("Nombres en un Set: " + setNames);

        // ---------- count ----------
        // Cuenta los nombres que contienen la letra "a"
        long count = names.stream()
                .filter(n -> n.contains("a"))
                .count();
        System.out.println("Cantidad de nombres que contienen 'a': " + count);

        // ---------- reduce ----------
        // Suma todos los números de la lista
        int sum = numbers.stream()
                .reduce(0, (result, number) -> result + number);
        System.out.println("Suma de los números: " + sum);

        // ---------- forEach ----------
        // Convierte a mayúsculas e imprime cada nombre
        System.out.println("Nombres en mayúsculas:");
        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
