package com.cincout.proyecto.function;

import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * Ejemplo del uso de las interfaces funcionales {@link Function} y {@link BiFunction}.
 *
 * <p>
 * - Un {@code Function<T, R>} representa una función que recibe un argumento de tipo {@code T}
 *   y devuelve un resultado de tipo {@code R}.
 * </p>
 *
 * <p>
 * - Un {@code BiFunction<T, U, R>} representa una función que recibe dos argumentos de tipo {@code T} y {@code U},
 *   y devuelve un resultado de tipo {@code R}.
 * </p>
 *
 * Este ejemplo muestra cómo implementar y utilizar estas interfaces en Java.
 */
public class FunctionExample {

    /**
     * Método principal que ejecuta ejemplos de uso de {@link Function} y {@link BiFunction}.
     *
     * @param args argumentos de consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {
        // Ejemplo de Function: obtiene la longitud de un String
        Function<String, Integer> strLng = String::length;

        // Se aplica la función a la palabra "Programacion"
        int length = strLng.apply("Programacion");

        // Imprime: "La longitud es: 12"
        System.out.println("La longitud es: " + length);

        // Ejemplo de BiFunction: suma dos enteros y devuelve un String con el resultado
        BiFunction<Integer, Integer, String> sumToString = (a, b) -> "Resultado: " + (a + b);

        // Se aplica la BiFunction con 7 y 5
        String result = sumToString.apply(7, 5);

        // Imprime: "Resultado: 12"
        System.out.println(result);
    }
}
