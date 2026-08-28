package org.example.catalogoproductosapi.documents;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "productos")
@Data
@NoArgsConstructor
public class Producto {

    @Id
    private String id;

    @NotBlank(message = "el sku no puede ser vacio")
    @Pattern(regexp = "^[A-Za-z0-9]+-[A-Za-z0-9]{3}$", message = "el sku no cumple el formato correcto")
    private String sku;

    @NotBlank(message = "el nombre del producto no puede ser vacio")
    private String nombre;

    @NotNull(message = "el producto debe llevar precio")
    @Min(value = 1, message = "el valor minimo de coste de un producto debe ser al menos 1")
    private double precio;

    @NotBlank(message = "la categoria no puede ser vacia")
    private String categoria;

    public Producto(String sku, String nombre, double precio, String categoria) {
        this.sku = sku;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }
}
