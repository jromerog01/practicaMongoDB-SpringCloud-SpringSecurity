package org.example.practicamongodb.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record AddProductoCarritoDTO (

    @NotBlank
    String sku,

    @Min(1)
    int cantidad

) {}
