package org.example.catalogoproductosapi.services;

import org.example.catalogoproductosapi.documents.Producto;
import org.example.catalogoproductosapi.dtos.ProductoSaveDTO;

import java.util.List;

public interface ProductoService {

    Producto findById(String id);
    List<Producto> findAll();
    Producto save(ProductoSaveDTO p);
    Producto findBySku(String sku);

}
