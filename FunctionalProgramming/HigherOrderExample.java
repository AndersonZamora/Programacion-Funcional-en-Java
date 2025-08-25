package com.cincout.proyecto.FunctionalProgramming;

import com.cincout.proyecto.interfaces.IOperation;

/**
 * Ejemplo de una función de orden superior (Higher-Order Function) en Java.
 *
 * Una función de orden superior es aquella que:
 * - Puede recibir funciones como parámetros.
 * - Puede devolver funciones como resultado.
 *
 * En este caso, la función {@code applyOperation} recibe dos enteros y
 * una operación (representada por la interfaz funcional {@link IOperation}),
 * y aplica dicha operación a los números.
 */
public class HigherOrderExample {

    /**
     * Método principal del programa.
     *
     * @param args argumentos pasados por consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {
        // Se llama a applyOperation con los números 6 y 2,
        // y se pasa una función lambda que realiza la multiplicación.
        applyOperation(6, 2, (a, b) -> a * b);
    }

    /**
     * Función de orden superior que recibe dos números enteros y una operación,
     * aplica la operación y muestra el resultado.
     *
     * @param a  primer número
     * @param b  segundo número
     * @param op operación a realizar, representada por la interfaz {@link IOperation}
     */
    static void applyOperation(int a, int b, IOperation op) {
        // Se ejecuta la operación definida en la interfaz funcional
        int result = op.operation(a, b);

        // Se imprime el resultado en consola
        System.out.println("El resultado de la operación es: " + result);
    }
}
