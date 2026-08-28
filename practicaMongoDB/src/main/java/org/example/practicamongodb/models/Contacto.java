package org.example.practicamongodb.models;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class Contacto {

    @NotBlank
    private String nombre;

    @Pattern(regexp = "^\\d{10}$")
    private String telefono;

}
