package org.example.practicamongodb.controllers;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.example.practicamongodb.dto.AddProductoCarritoDTO;
import org.example.practicamongodb.models.Carrito;
import org.example.practicamongodb.models.Producto;
import org.example.practicamongodb.services.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
@Validated
public class CarritoController {

    @Autowired
    private CarritoService service;

    @GetMapping
    public List<Producto> getCarrito(){
        return service.getCarrito();
    }

    @PostMapping
    public List<Producto> addProducto(@Valid @RequestBody AddProductoCarritoDTO producto){
        return service.addProducto(producto);
    }

    @PatchMapping("/{sku}")
    public List<Producto> removeProducto(@NotBlank @PathVariable String sku){
        return service.removeProducto(sku);
    }

}
