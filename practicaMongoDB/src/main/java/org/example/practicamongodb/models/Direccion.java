package org.example.practicamongodb.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class Direccion {

    @NotBlank
    private String calle;

    @NotBlank
    private String numero;

    @NotBlank
    private String colonia;

    @NotBlank
    @Pattern(regexp = "^\\d{5}$")
    private String codigoPostal;

}
