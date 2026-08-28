package org.example.catalogoproductosapi.controllers;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.example.catalogoproductosapi.documents.Producto;
import org.example.catalogoproductosapi.dtos.ProductoSaveDTO;
import org.example.catalogoproductosapi.services.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Validated
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping
    public List<Producto> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Producto findById(@PathVariable String id){
        return service.findById(id);
    }

    @PostMapping
    public Producto save(@Valid @RequestBody ProductoSaveDTO producto){
        return service.save(producto);
    }


    @GetMapping(params = "sku")
    public Producto findBySku(
            @RequestParam
            @NotBlank
            @Pattern(regexp = "^[A-Za-z0-9]+-[A-Za-z0-9]{3}$", message = "el sku no cumple el formato correcto")
            String sku
    ){
        return service.findBySku(sku);
    }

}
