package com.cincout.proyecto.FunctionalProgramming;

import java.util.function.Function;

/**
 * Clase que ejemplifica el uso de una función pura dentro del paradigma
 * de programación funcional en Java.
 *
 * Una función pura:
 * - Siempre devuelve el mismo resultado para los mismos parámetros.
 * - No tiene efectos secundarios (no modifica variables externas ni el estado del programa).
 */
public class PureFunction {

    /**
     * Método principal que inicia la ejecución del programa.
     *
     * @param args argumentos pasados por consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {
        functionalPrograming();
    }

    /**
     * Ejemplo de programación funcional en Java utilizando la interfaz {@link Function}.
     *
     * En este caso, se define una función pura que multiplica un número por 2.
     * La función se aplica a un valor de ejemplo (4) y se imprime el resultado.
     */
    public static void functionalPrograming() {
        // Definición de una función pura: f(x) = x * 2
        Function<Integer, Integer> multiply = (num) -> num * 2;

        // Se aplica la función al valor 4
        Integer result = multiply.apply(4);

        // Se imprime el resultado en consola: 8
        System.out.println(result);
    }
}
