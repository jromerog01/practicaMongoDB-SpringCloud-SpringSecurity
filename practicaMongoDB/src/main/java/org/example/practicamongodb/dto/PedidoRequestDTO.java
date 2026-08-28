package org.example.practicamongodb.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.practicamongodb.models.Contacto;
import org.example.practicamongodb.models.Direccion;

public record PedidoRequestDTO (
    @NotBlank (message = "El nombre no puede ser vacio")
    String nombre,

    @NotBlank(message = "El email no tiene el formato correcto")
    @Email
    String email,

    @NotBlank (message = "El estatus no puede ser vacio")
    String estatus,

    @Valid
    Direccion direccion,



    @Valid
    Contacto contacto,

    @NotNull (message = "Se debe incluir un idGestor")
    String idGestor
){}
