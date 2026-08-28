package org.example.practicamongodb.dto.external;

public record ProductoResponseDTO (
     String sku,
     String nombre,
     double precio,
     String categoria
){}
