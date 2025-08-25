package com.cincout.proyecto.record;

import java.util.Objects;

public record ProductDto(String name, double price) {
    public ProductDto {
        Objects.requireNonNull(name);
    }

    public void  methodStatic(){
        System.out.println("Hola loco munod");
    }
}
