package com.cincout.proyecto;

import com.cincout.proyecto.interfaces.IOperation;

/**
 * Ejemplo de uso de expresiones lambda en Java junto con interfaces funcionales.
 *
 * La clase {@code ExpressionsLambda} muestra dos formas de implementar la interfaz {@link IOperation}:
 * <ul>
 *     <li>Mediante una clase anónima interna.</li>
 *     <li>Mediante una expresión lambda.</li>
 * </ul>
 *
 * Esto ilustra cómo las lambdas simplifican la escritura de código cuando se trabaja
 * con interfaces funcionales.
 */
public class ExpressionsLambda {

    /**
     * Método principal del programa.
     *
     * @param args argumentos pasados por consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {

        // Implementación de IOperation mediante una clase anónima
        IOperation operation = new IOperation() {
            @Override
            public int operation(int a, int b) {
                return a + b; // Suma de los dos enteros
            }
        };

        // Uso de la implementación anónima
        System.out.println(operation.operation(5, 9)); // Imprime 14

        // Implementación de IOperation mediante una expresión lambda
        IOperation multiply = (a, b) -> a * b;

        // Uso de la implementación lambda
        System.out.println(multiply.operation(4, 5)); // Imprime 20
    }
}
