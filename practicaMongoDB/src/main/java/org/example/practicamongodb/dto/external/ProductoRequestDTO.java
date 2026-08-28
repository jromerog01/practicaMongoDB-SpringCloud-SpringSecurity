package org.example.practicamongodb.dto.external;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ProductoRequestDTO (
        @NotBlank(message = "el sku no puede ser vacio")
        @Pattern(regexp = "^[A-Za-z0-9]+-[A-Za-z0-9]{3}$")
        String sku,

        @NotBlank(message = "el nombre del producto no puede ser vacio")
        String nombre,

        @NotNull(message = "el producto debe llevar precio")
        @Min(value = 1, message = "el valor minimo de coste de un producto debe ser al menos 1")
        double precio,

        @NotBlank(message = "la categoria no puede ser vacia")
        String categoria

){}
