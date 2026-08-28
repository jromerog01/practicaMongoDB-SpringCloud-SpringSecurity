package org.example.practicamongodb.services;

import org.example.practicamongodb.dto.AddProductoCarritoDTO;
import org.example.practicamongodb.models.Producto;

import java.util.List;

public interface CarritoService {

    List<Producto> getCarrito();
    List<Producto> addProducto(AddProductoCarritoDTO p);
    List<Producto> removeProducto(String sku);




}
