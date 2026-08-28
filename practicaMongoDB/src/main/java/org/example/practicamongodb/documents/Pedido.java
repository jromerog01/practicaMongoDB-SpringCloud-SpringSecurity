package org.example.practicamongodb.documents;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.practicamongodb.models.Contacto;
import org.example.practicamongodb.models.Direccion;
import org.example.practicamongodb.models.Producto;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "pedidos")
public class Pedido {

    @Id
    private String id;

    private String nombre;
    private String email;
    private String estatus;
    private Direccion direccion;
    private Contacto contacto;
    private Producto[] productos;

    @DBRef
    @NotNull
    private Usuario gestor;

    public Pedido(String nombre, String email, String estatus, Direccion direccion, Contacto contacto, @NotEmpty @Valid Producto[] productos, Usuario gestor) {
        this.nombre = nombre;
        this.email = email;
        this.estatus = estatus;
        this.direccion = direccion;
        this.contacto = contacto;
        this.productos = productos;
        this.gestor = gestor;
    }
}
