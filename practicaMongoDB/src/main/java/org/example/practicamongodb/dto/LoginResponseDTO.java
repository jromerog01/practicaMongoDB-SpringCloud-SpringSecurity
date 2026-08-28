package org.example.practicamongodb.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginResponseDTO (
        @NotBlank
        String token
){}
