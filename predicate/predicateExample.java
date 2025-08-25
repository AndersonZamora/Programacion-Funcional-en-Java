package com.cincout.proyecto.predicate;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

/**
 * Ejemplo del uso de las interfaces funcionales {@link Predicate} y {@link BiPredicate}.
 *
 * <p>
 * Un {@code Predicate<T>} representa una función que recibe un argumento de tipo {@code T}
 * y devuelve un valor booleano. Normalmente se utiliza para realizar validaciones o
 * comprobaciones condicionales.
 * </p>
 *
 * <p>
 * Un {@code BiPredicate<T, U>} representa una función que recibe dos argumentos
 * y devuelve un valor booleano.
 * </p>
 */
public class predicateExample {

    /**
     * Método principal que ejecuta los ejemplos de uso de {@link Predicate} y {@link BiPredicate}.
     *
     * @param args argumentos de consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {
        // Ejemplo de Predicate: verifica si un número es par
        Predicate<Integer> isEven = x -> x % 2 == 0;

        // Se prueba el Predicate con el valor 5
        boolean result = isEven.test(5);

        // Resultado: false, ya que 5 no es par
        System.out.println("¿Es par?: " + result);

        // Ejemplo de BiPredicate: verifica si la longitud de una cadena es igual a un número dado
        BiPredicate<String, Integer> checkLength = (str, len) -> str.length() == len;

        // Se prueba el BiPredicate con "Hola" y 4
        result = checkLength.test("Hola", 4);

        // Resultado: true, ya que "Hola" tiene longitud 4
        System.out.println("¿La longitud es igual?: " + result);
    }
}
