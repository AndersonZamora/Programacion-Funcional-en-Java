package com.cincout.proyecto.collections;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * Ejemplo del uso de la API {@link Stream} en Java para el procesamiento de colecciones.
 *
 * <p>Este ejemplo muestra:</p>
 * <ul>
 *   <li>Uso de {@code filter} para obtener elementos que cumplen una condición.</li>
 *   <li>Uso de {@code map} para transformar elementos de una lista.</li>
 *   <li>Uso de {@code toList()} para recolectar los resultados en una nueva lista.</li>
 * </ul>
 */
public class ExampleStream {

    /**
     * Método principal que demuestra operaciones con {@link Stream}.
     *
     * @param args argumentos de consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {
        // ---------- Ejemplo 1: filter ----------
        List<String> fruits = Arrays.asList("Manzan", "Banna", "Kiwi");

        // Se crea un Stream, se filtran las frutas con longitud mayor a 5 y se recolectan en una lista
        List<String> filterFruits = fruits
                .stream()
                .filter(f -> f.length() > 5)
                .toList();

        // Imprime la lista original
        System.out.println(fruits);

        // Imprime la lista filtrada (solo frutas con más de 5 caracteres)
        System.out.println(filterFruits);

        // ---------- Ejemplo 2: map ----------
        List<Integer> numbers = Arrays.asList(2, 3, 4, 5, 6, 8, 9);

        // Se crea un Stream, se eleva cada número al cuadrado y se recolecta en una lista
        List<Integer> integersSquare = numbers
                .stream()
                .map(n -> n * n)
                .toList();

        // Imprime la lista resultante con los cuadrados
        System.out.println(integersSquare);
    }
}
