package org.example.practicamongodb.clients;

import org.example.practicamongodb.dto.external.ProductoRequestDTO;
import org.example.practicamongodb.dto.external.ProductoResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(url = "localhost:8081/api/productos", name = "Catalogo")
public interface CatalogoFeignClient{

    @GetMapping
    List<ProductoResponseDTO> findAll();

    @GetMapping(params = "sku")
    ProductoResponseDTO findBySku(@RequestParam String sku);

    @PostMapping
    ProductoResponseDTO saveProducto(@RequestBody ProductoRequestDTO p);




}
