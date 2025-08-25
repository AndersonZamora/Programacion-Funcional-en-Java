package com.cincout.proyecto.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/**
 * Ejemplo de uso de colecciones en Java junto con programación funcional.
 *
 * <p>Este ejemplo muestra:</p>
 * <ul>
 *   <li>Uso de {@code forEach} para recorrer listas.</li>
 *   <li>Uso de {@link Consumer} como implementación de acciones sobre elementos.</li>
 *   <li>Uso de {@code removeIf} para eliminar elementos que cumplen una condición.</li>
 *   <li>Uso de {@code replaceAll} para modificar todos los elementos de una lista.</li>
 * </ul>
 */
public class ExampleCollections {

    /**
     * Método principal que ejecuta diferentes operaciones sobre listas.
     *
     * @param args argumentos de consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {

        // ---------- Ejemplo 1: forEach con referencia a método ----------
        List<String> names = Arrays.asList("Anderson", "Ana");

        // Imprime cada nombre usando referencia a método
        names.forEach(System.out::println);

        // ---------- Ejemplo 2: forEach con Consumer ----------
        Consumer<String> name = (n) -> System.out.println(n);

        // Aplica el Consumer a cada elemento de la lista
        names.forEach(name);

        // ---------- Ejemplo 3: removeIf ----------
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));

        // Elimina los números pares de la lista
        numbers.removeIf(n -> n % 2 == 0);

        // Imprime la lista resultante: [1, 3, 5]
        System.out.println(numbers);

        // ---------- Ejemplo 4: replaceAll ----------
        List<String> words = new ArrayList<>(List.of("Java", "String", "lambda"));

        // Convierte cada palabra a mayúsculas
        words.replaceAll(word -> word.toUpperCase());

        // Imprime la lista resultante: [JAVA, STRING, LAMBDA]
        System.out.println(words);
    }
}
