package org.example.practicamongodb.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Producto {

    @NotBlank
    @Pattern(regexp = "^[A-Za-z0-9]+-[A-Za-z0-9]{3}$", message = "el sku no cumple el formato correcto")
    private String sku;

    @NotBlank
    private String nombre;

    @Min(1)
    private double precio;

    @NotBlank
    private String categoria;

    @Min(1)
    private int cantidad;

}
