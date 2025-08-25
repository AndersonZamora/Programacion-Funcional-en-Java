package com.cincout.proyecto.supplier;

import java.util.function.Supplier;

/**
 * Ejemplo del uso de la interfaz funcional {@link Supplier}.
 *
 * <p>
 * Un {@code Supplier<T>} representa una función que no recibe argumentos,
 * pero devuelve un valor de tipo {@code T}. Generalmente se utiliza
 * como una "fábrica de objetos" o para proveer valores bajo demanda.
 * </p>
 *
 * En este ejemplo se utiliza un {@code Supplier<Person>} para crear
 * instancias de la clase {@code Person}.
 */
public class SupplierExample {

    /**
     * Método principal que demuestra cómo usar un {@link Supplier}.
     *
     * @param args argumentos de consola (no utilizados en este ejemplo).
     */
    public static void main(String[] args) {
        // Supplier que referencia al constructor de la clase Person
        Supplier<Person> personFactory = Person::new;

        // Se crea una nueva instancia de Person a través del Supplier
        Person p1 = personFactory.get();

        // Se establece el nombre de la persona
        p1.setName("Anderson");

        // Se imprime el nombre en consola
        System.out.println(p1.getName());
    }
}
