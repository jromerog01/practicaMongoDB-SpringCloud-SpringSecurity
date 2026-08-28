package org.example.practicamongodb.models;

import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Getter
@Component
public class Carrito {

    private List<Producto> carrito = new ArrayList<>();

}
