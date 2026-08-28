package org.example.practicamongodb.dto;

import jakarta.validation.constraints.Size;

public record UpdateContrasenaRequestDTO(

        @Size(min = 5, max = 30,  message = "la contrasena debe de tener al menos 11 caracteres y no mas de 30 caracteres")
        String nueva
){}
