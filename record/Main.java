package com.cincout.proyecto.record;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Ejemplo práctico del uso de {@code record} junto con la API Stream de Java.
 *
 * <h2>Operaciones demostradas:</h2>
 * <ul>
 *   <li>Mapeo de productos con descuento.</li>
 *   <li>Agrupación de productos por rango de precio ("Caro" / "Barato").</li>
 *   <li>Conteo de productos por rango de precio.</li>
 *   <li>Cálculo del total de precios (reduce).</li>
 *   <li>Construcción de un resumen de productos en formato texto.</li>
 *   <li>Obtención de precios únicos (Set).</li>
 *   <li>Conversión a {@link Map} con manejo de duplicados.</li>
 *   <li>Filtrado de productos caros desde un Map.</li>
 * </ul>
 */
public class Main {
    public static void main(String[] args) {

        // ---------- Lista de productos ----------
        List<ProductDto> products = List.of(
                new ProductDto("Notebook", 1200.0),
                new ProductDto("Mouse", 25.5),
                new ProductDto("Keyboard", 55.0),
                new ProductDto("Keyboard", 89.0) // mismo nombre, distinto precio
        );

        // ---------- map + format ----------
        // Aplica un 10% de descuento y convierte a String formateado
        List<String> discountedProducts = products.stream()
                .map(p -> new ProductDto(
                        p.name(),
                        p.price() * 0.9
                )).map(p -> String.format(
                        "%s: $%.2f", p.name(), p.price()
                )).toList();

        System.out.println("Productos con descuento: " + discountedProducts);

        // ---------- groupingBy ----------
        // Agrupa productos en "Caro" o "Barato"
        Map<String, List<ProductDto>> byPriceRange = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.price() > 50.0 ? "Caro" : "Barato"
                ));

        // Agrupa y cuenta productos en cada rango
        Map<String, Long> countByRange = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.price() > 50.0 ? "Caro" : "Barato",
                        Collectors.counting()
                ));

        System.out.println("Productos agrupados por rango: " + byPriceRange);
        System.out.println("Conteo por rango: " + countByRange);

        // ---------- reduce ----------
        // Suma total de los precios
        Double total = products.stream()
                .map(ProductDto::price)
                .reduce(0.0, Double::sum);

        System.out.println("Total de precios: " + total);

        // Construye un resumen concatenado con nombres y precios
        String productSummary = products.stream()
                .map(p -> p.name() + "($" + p.price() + ")")
                .reduce("", (s1, s2) -> s1.isEmpty() ? s2 : s1 + " | " + s2);

        System.out.println("Resumen de productos: " + productSummary);

        // ---------- distinct con Set ----------
        // Precios únicos
        Set<Double> uniquePrices = products.stream()
                .map(ProductDto::price)
                .collect(Collectors.toSet());

        System.out.println("Precios únicos: " + uniquePrices);

        // ---------- toMap con merge ----------
        // Convierte la lista en un Map, si hay duplicado (Keyboard) se queda con el último valor
        Map<String, Double> productMap = products.stream()
                .collect(Collectors.toMap(
                        ProductDto::name,
                        ProductDto::price,
                        (oldVal, newVal) -> newVal // regla de reemplazo
                ));

        System.out.println("Mapa de productos: " + productMap);

        // ---------- stream desde entrySet ----------
        // Filtra solo los productos caros del Map (> 50.00)
        List<ProductDto> expensiveProducts = productMap.entrySet()
                .stream()
                .filter(e -> e.getValue() > 50.00)
                .map(e -> new ProductDto(e.getKey(), e.getValue()))
                .toList();

        System.out.println("Productos caros filtrados desde Map: " + expensiveProducts);
    }
}
