package org.example.practicamongodb.services.impl;

import org.example.practicamongodb.clients.CatalogoFeignClient;
import org.example.practicamongodb.dto.external.ProductoResponseDTO;
import org.example.practicamongodb.services.CatalogoProductosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogoProductosServiceImpl implements CatalogoProductosService {

    @Autowired
    private CatalogoFeignClient client;

    @Override
    public List<ProductoResponseDTO> findAll() {
        return client.findAll();
    }


    @Override
    public ProductoResponseDTO findBySku(String sku) {
        return client.findBySku(sku);
    }
}
