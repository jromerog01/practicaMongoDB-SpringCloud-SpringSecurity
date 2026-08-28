package org.example.practicamongodb.services;

import org.example.practicamongodb.dto.external.ProductoResponseDTO;

import java.util.List;

public interface CatalogoProductosService {

    List<ProductoResponseDTO> findAll();
    ProductoResponseDTO findBySku(String sku);



}
