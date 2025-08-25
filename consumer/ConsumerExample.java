package com.cincout.proyecto.consumer;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

/**
 * Ejemplo del uso de las interfaces funcionales {@link Consumer} y {@link BiConsumer}.
 *
 * <p>
 * - Un {@code Consumer<T>} representa una operación que acepta un único argumento
 *   de tipo {@code T} y no devuelve ningún resultado (es decir, produce un efecto).
 * </p>
 *
 * <p>
 * - Un {@code BiConsumer<T, U>} representa una operación que acepta dos argumentos
 *   y tampoco devuelve un resultado.
 * </p>
 *
 * Este ejemplo demuestra cómo utilizar ambas interfaces funcionales en Java.
 */
public class ConsumerExample {

    /**
     * Método principal que ejecuta ejemplos de uso de {@link Consumer} y {@link BiConsumer}.
     *
     * @param args argumentos de consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {
        // Ejemplo de Consumer: imprime una cadena en mayúsculas
        Consumer<String> printUpper = s -> System.out.println(s.toUpperCase());

        // Uso del Consumer con la cadena "Hola loco mundo"
        printUpper.accept("Hola loco mundo"); // Imprime "HOLA LOCO MUNDO"

        // Ejemplo de BiConsumer: imprime una palabra varias veces
        BiConsumer<String, Integer> repeat = (word, times) -> {
            for (int i = 0; i < times; i++) {
                System.out.println(word);
            }
        };

        // Uso del BiConsumer con "Hola" repetido 3 veces
        repeat.accept("Hola", 3);
    }
}
