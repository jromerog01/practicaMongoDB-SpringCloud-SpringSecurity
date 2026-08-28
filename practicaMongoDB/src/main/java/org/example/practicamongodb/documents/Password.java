package org.example.practicamongodb.documents;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "passwords")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Password {

    @Id
    private String id;

    @NotBlank
    private String password;

    private LocalDateTime fechaCreacion;

    @DBRef
    @NotNull
    private Usuario usuario;


    public Password(String password, LocalDateTime fechaCreacion, Usuario usuario) {
        this.password = password;
        this.fechaCreacion = fechaCreacion;
        this.usuario = usuario;
    }
}
