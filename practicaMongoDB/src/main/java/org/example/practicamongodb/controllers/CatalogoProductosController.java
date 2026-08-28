package org.example.practicamongodb.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.practicamongodb.clients.CatalogoFeignClient;
import org.example.practicamongodb.dto.external.ProductoRequestDTO;
import org.example.practicamongodb.dto.external.ProductoResponseDTO;
import org.example.practicamongodb.services.CatalogoProductosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/catalogo")
public class CatalogoProductosController {

    private final CatalogoProductosService service;
    private final CatalogoFeignClient client;

    @GetMapping
    public List<ProductoResponseDTO> findAll(){
        return service.findAll();
    }


    @GetMapping(params = "sku")
    public ProductoResponseDTO findBySku(@Valid @RequestParam String sku){
        return service.findBySku(sku);
    }

    @PostMapping
    public ProductoResponseDTO saveProducto(@Valid @RequestBody ProductoRequestDTO producto){
        return client.saveProducto(producto);
    }




}
