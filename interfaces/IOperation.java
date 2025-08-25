package com.cincout.proyecto.interfaces;

/**
 * Interfaz funcional que representa una operación entre dos números enteros.
 *
 * Al estar anotada con {@code @FunctionalInterface}, garantiza que
 * solo puede contener un único método abstracto.
 *
 * Esto permite que se utilice en expresiones lambda o referencias a métodos.
 *
 * Ejemplo de uso:
 * <pre>
 *     IOperation suma = (a, b) -> a + b;
 *     int resultado = suma.operation(5, 3); // Devuelve 8
 * </pre>
 */
@FunctionalInterface
public interface IOperation {

    /**
     * Método abstracto que representa la operación a realizar.
     *
     * @param a primer operando
     * @param b segundo operando
     * @return resultado de aplicar la operación entre {@code a} y {@code b}
     */
    int operation(int a, int b);
}
